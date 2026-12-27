package com.hogar.gerontologico.dao;

import com.hogar.gerontologico.config.JpaUtil;
import com.hogar.gerontologico.model.AdultoMayor;
import com.hogar.gerontologico.model.EstadoAdulto;
import jakarta.persistence.EntityManager;

import java.util.List;

public class AdultoMayorDao extends GenericDao<AdultoMayor> {
    public AdultoMayorDao() {
        super(AdultoMayor.class);
    }

    @Override
    public List<AdultoMayor> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT a FROM AdultoMayor a " +
                            "LEFT JOIN FETCH a.acudiente " +
                            "LEFT JOIN FETCH a.habitacion hab " +
                            "LEFT JOIN FETCH hab.hogar " +
                            "ORDER BY a.nombre",
                    AdultoMayor.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<AdultoMayor> findByEstado(EstadoAdulto estado) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT a FROM AdultoMayor a " +
                            "LEFT JOIN FETCH a.acudiente " +
                            "LEFT JOIN FETCH a.habitacion hab " +
                            "LEFT JOIN FETCH hab.hogar " +
                            "WHERE a.estado = :estado ORDER BY a.nombre",
                    AdultoMayor.class)
                    .setParameter("estado", estado)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<AdultoMayor> search(String text) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String like = "%" + text.toLowerCase() + "%";
            return em.createQuery(
                    "SELECT a FROM AdultoMayor a " +
                            "LEFT JOIN FETCH a.acudiente " +
                            "LEFT JOIN FETCH a.habitacion hab " +
                            "LEFT JOIN FETCH hab.hogar " +
                            "WHERE LOWER(a.nombre) LIKE :text OR LOWER(a.documento) LIKE :text ORDER BY a.nombre",
                    AdultoMayor.class)
                    .setParameter("text", like)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
