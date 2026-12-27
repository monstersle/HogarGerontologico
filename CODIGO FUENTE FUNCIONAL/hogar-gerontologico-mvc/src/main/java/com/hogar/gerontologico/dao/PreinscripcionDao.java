package com.hogar.gerontologico.dao;

import com.hogar.gerontologico.config.JpaUtil;
import com.hogar.gerontologico.model.Preinscripcion;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class PreinscripcionDao extends GenericDao<Preinscripcion> {
    public PreinscripcionDao() {
        super(Preinscripcion.class);
    }

    @Override
    public List<Preinscripcion> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT DISTINCT p FROM Preinscripcion p " +
                            "JOIN FETCH p.acudiente " +
                            "JOIN FETCH p.adulto " +
                            "LEFT JOIN FETCH p.entrevista " +
                            "LEFT JOIN FETCH p.visitaDiagnostica " +
                            "ORDER BY p.id DESC",
                    Preinscripcion.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Optional<Preinscripcion> findFullById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<Preinscripcion> result = em.createQuery(
                    "SELECT DISTINCT p FROM Preinscripcion p " +
                            "JOIN FETCH p.acudiente " +
                            "JOIN FETCH p.adulto " +
                            "LEFT JOIN FETCH p.entrevista " +
                            "LEFT JOIN FETCH p.visitaDiagnostica " +
                            "WHERE p.id = :id",
                    Preinscripcion.class)
                    .setParameter("id", id)
                    .getResultList();
            return result.stream().findFirst();
        } finally {
            em.close();
        }
    }
}
