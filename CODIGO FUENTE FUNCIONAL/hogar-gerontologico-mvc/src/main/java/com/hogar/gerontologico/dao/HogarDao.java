package com.hogar.gerontologico.dao;

import com.hogar.gerontologico.config.JpaUtil;
import com.hogar.gerontologico.model.HogarGerontologico;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class HogarDao extends GenericDao<HogarGerontologico> {
    public HogarDao() {
        super(HogarGerontologico.class);
    }

    public List<HogarGerontologico> findActivos() {
        return list("SELECT h FROM HogarGerontologico h WHERE h.activo = true ORDER BY h.nombre");
    }

    public Optional<HogarGerontologico> findByIdWithHabitaciones(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<HogarGerontologico> result = em.createQuery(
                            "SELECT DISTINCT h FROM HogarGerontologico h LEFT JOIN FETCH h.habitaciones WHERE h.id = :id",
                            HogarGerontologico.class)
                    .setParameter("id", id)
                    .getResultList();
            return result.stream().findFirst();
        } finally {
            em.close();
        }
    }
}
