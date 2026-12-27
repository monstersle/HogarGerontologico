package com.hogar.gerontologico.service;

import com.hogar.gerontologico.config.JpaUtil;
import com.hogar.gerontologico.dao.PreinscripcionDao;
import com.hogar.gerontologico.model.Acudiente;
import com.hogar.gerontologico.model.AdultoMayor;
import com.hogar.gerontologico.model.CategoriaServicio;
import com.hogar.gerontologico.model.Entrevista;
import com.hogar.gerontologico.model.EstadoAdulto;
import com.hogar.gerontologico.model.EstadoSolicitud;
import com.hogar.gerontologico.model.Habitacion;
import com.hogar.gerontologico.model.Preinscripcion;
import com.hogar.gerontologico.model.VisitaDiagnostica;
import com.hogar.gerontologico.util.ValidationUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PreinscripcionService {
    private final PreinscripcionDao preinscripcionDao = new PreinscripcionDao();

    public Preinscripcion registrarPreinscripcion(String nombreAcudiente,
                                                  String correoAcudiente,
                                                  String telefono,
                                                  String direccion,
                                                  String nombreAdulto,
                                                  String documentoAdulto,
                                                  LocalDate fechaNacimiento,
                                                  CategoriaServicio categoria) {
        ValidationUtil.requireText(nombreAcudiente, "nombre del acudiente");
        ValidationUtil.requireEmail(correoAcudiente);
        ValidationUtil.requireText(nombreAdulto, "nombre del adulto mayor");
        ValidationUtil.requireText(documentoAdulto, "documento del adulto mayor");
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no es válida.");
        }
        Acudiente acudiente = new Acudiente(nombreAcudiente, correoAcudiente, telefono, direccion);
        AdultoMayor adulto = new AdultoMayor(nombreAdulto, documentoAdulto, fechaNacimiento, categoria, acudiente);
        Preinscripcion preinscripcion = new Preinscripcion(acudiente, adulto, categoria);
        return preinscripcionDao.save(preinscripcion);
    }

    public void programarEntrevista(Long preinscripcionId, LocalDate fecha, LocalTime hora, String observaciones) {
        if (fecha == null || hora == null) {
            throw new IllegalArgumentException("La fecha y hora de la entrevista son obligatorias.");
        }
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Preinscripcion p = em.find(Preinscripcion.class, preinscripcionId);
            if (p == null) {
                throw new IllegalArgumentException("Preinscripción no encontrada.");
            }
            Entrevista entrevista = p.getEntrevista();
            if (entrevista == null) {
                entrevista = new Entrevista(fecha, hora, observaciones, p);
                p.setEntrevista(entrevista);
                em.persist(entrevista);
            } else {
                entrevista.setFecha(fecha);
                entrevista.setHora(hora);
                entrevista.setObservaciones(observaciones);
            }
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public void programarVisitaDiagnostica(Long preinscripcionId, LocalDate fecha, LocalTime hora, String observaciones) {
        if (fecha == null || hora == null) {
            throw new IllegalArgumentException("La fecha y hora de la visita son obligatorias.");
        }
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Preinscripcion p = em.find(Preinscripcion.class, preinscripcionId);
            if (p == null) {
                throw new IllegalArgumentException("Preinscripción no encontrada.");
            }
            VisitaDiagnostica visita = p.getVisitaDiagnostica();
            if (visita == null) {
                visita = new VisitaDiagnostica(fecha, hora, observaciones, p);
                p.setVisitaDiagnostica(visita);
                em.persist(visita);
            } else {
                visita.setFecha(fecha);
                visita.setHora(hora);
                visita.setObservaciones(observaciones);
            }
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public void rechazar(Long preinscripcionId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Preinscripcion p = em.find(Preinscripcion.class, preinscripcionId);
            if (p == null) throw new IllegalArgumentException("Preinscripción no encontrada.");
            p.setEstado(EstadoSolicitud.RECHAZADA);
            p.getAdulto().setEstado(EstadoAdulto.INACTIVO);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public void aprobarYAsignar(Long preinscripcionId, Long habitacionId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Preinscripcion p = em.find(Preinscripcion.class, preinscripcionId);
            if (p == null) throw new IllegalArgumentException("Preinscripción no encontrada.");
            Habitacion habitacion = em.createQuery(
                            "SELECT DISTINCT h FROM Habitacion h LEFT JOIN FETCH h.ocupantes WHERE h.id = :id",
                            Habitacion.class)
                    .setParameter("id", habitacionId)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Habitación no encontrada."));
            if (!habitacion.tieneDisponibilidad()) {
                throw new IllegalArgumentException("La habitación no tiene disponibilidad.");
            }
            AdultoMayor adulto = p.getAdulto();
            adulto.setEstado(EstadoAdulto.ACTIVO);
            adulto.setCategoria(habitacion.getTipo());
            adulto.setHabitacion(habitacion);
            if (!habitacion.getOcupantes().contains(adulto)) {
                habitacion.getOcupantes().add(adulto);
            }
            p.setEstado(EstadoSolicitud.APROBADA);
            habitacion.actualizarEstadoPorOcupacion();
            em.merge(p);
            em.merge(adulto);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public List<Preinscripcion> listar() {
        return preinscripcionDao.findAll();
    }
}
