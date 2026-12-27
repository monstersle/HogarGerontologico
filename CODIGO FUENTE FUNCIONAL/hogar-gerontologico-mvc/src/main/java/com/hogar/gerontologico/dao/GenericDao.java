package com.hogar.gerontologico.dao;

import com.hogar.gerontologico.config.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class GenericDao<T> {
    private final Class<T> entityClass;

    public GenericDao(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public T save(T entity) {
        return executeInTransaction(em -> {
            em.persist(entity);
            return entity;
        });
    }

    public T update(T entity) {
        return executeInTransaction(em -> em.merge(entity));
    }

    public Optional<T> findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return Optional.ofNullable(em.find(entityClass, id));
        } finally {
            em.close();
        }
    }

    public List<T> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
            return em.createQuery(jpql, entityClass).getResultList();
        } finally {
            em.close();
        }
    }

    public void deleteLogical(Long id, Consumer<T> deactivateAction) {
        executeInTransaction(em -> {
            T entity = em.find(entityClass, id);
            if (entity == null) {
                throw new IllegalArgumentException("Registro no encontrado con id: " + id);
            }
            deactivateAction.accept(entity);
            return null;
        });
    }

    protected <R> R executeInTransaction(Function<EntityManager, R> action) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            R result = action.apply(em);
            em.getTransaction().commit();
            return result;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    protected List<T> list(String jpql, Object... params) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<T> query = em.createQuery(jpql, entityClass);
            for (int i = 0; i < params.length; i += 2) {
                query.setParameter((String) params[i], params[i + 1]);
            }
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    protected Optional<T> single(String jpql, Object... params) {
        List<T> result = list(jpql, params);
        return result.stream().findFirst();
    }
}
