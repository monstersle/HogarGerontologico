package com.hogar.gerontologico.dao;

import com.hogar.gerontologico.config.JpaUtil;
import com.hogar.gerontologico.model.CategoriaServicio;
import com.hogar.gerontologico.model.Habitacion;
import com.hogar.gerontologico.model.EstadoHabitacion;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class HabitacionDao extends GenericDao<Habitacion> {
    public HabitacionDao() {
        super(Habitacion.class);
    }

    public List<Habitacion> findByHogar(Long hogarId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT DISTINCT hab FROM Habitacion hab " +
                            "LEFT JOIN FETCH hab.ocupantes " +
                            "JOIN FETCH hab.hogar " +
                            "WHERE hab.hogar.id = :hogarId ORDER BY hab.numero",
                    Habitacion.class)
                    .setParameter("hogarId", hogarId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Habitacion> findDisponibles(CategoriaServicio categoria) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT DISTINCT hab FROM Habitacion hab " +
                            "LEFT JOIN FETCH hab.ocupantes " +
                            "JOIN FETCH hab.hogar " +
                            "WHERE hab.tipo = :tipo AND hab.estado <> :estadoInhabilitada",
                    Habitacion.class)
                    .setParameter("tipo", categoria)
                    .setParameter("estadoInhabilitada", EstadoHabitacion.INHABILITADA)
                    .getResultList()
                    .stream()
                    .filter(Habitacion::tieneDisponibilidad)
                    .toList();
        } finally {
            em.close();
        }
    }

    public Optional<Habitacion> findByIdWithOcupantes(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<Habitacion> result = em.createQuery(
                    "SELECT DISTINCT hab FROM Habitacion hab " +
                            "LEFT JOIN FETCH hab.ocupantes " +
                            "JOIN FETCH hab.hogar " +
                            "WHERE hab.id = :id",
                    Habitacion.class)
                    .setParameter("id", id)
                    .getResultList();
            return result.stream().findFirst();
        } finally {
            em.close();
        }
    }
}
