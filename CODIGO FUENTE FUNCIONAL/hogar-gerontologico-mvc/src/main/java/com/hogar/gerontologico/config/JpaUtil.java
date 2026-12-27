package com.hogar.gerontologico.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public final class JpaUtil {
    private static final String PERSISTENCE_UNIT = "hogarPU";
    private static EntityManagerFactory emf;

    private JpaUtil() {
    }

    public static synchronized EntityManagerFactory getEntityManagerFactory() {
        if (emf == null || !emf.isOpen()) {
            Map<String, Object> properties = new HashMap<>();
            putEnvIfPresent(properties, "DB_URL", "jakarta.persistence.jdbc.url");
            putEnvIfPresent(properties, "DB_USER", "jakarta.persistence.jdbc.user");
            putEnvIfPresent(properties, "DB_PASSWORD", "jakarta.persistence.jdbc.password");
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT, properties);
        }
        return emf;
    }

    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    private static void putEnvIfPresent(Map<String, Object> properties, String envName, String jpaProperty) {
        String value = System.getenv(envName);
        if (value != null && !value.isBlank()) {
            properties.put(jpaProperty, value);
        }
    }
}
