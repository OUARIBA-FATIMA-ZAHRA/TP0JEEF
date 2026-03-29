package com.example.inventory_management.util;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DatabaseManager {

    private static volatile EntityManagerFactory entityManagerFactory;
    private static volatile SessionFactory sessionFactory;

    private DatabaseManager() {

    }

    public static EntityManagerFactory getEntityManagerFactory() {
        if (entityManagerFactory == null) {
            synchronized (DatabaseManager.class) {
                if (entityManagerFactory == null) {
                    try {
                        entityManagerFactory = Persistence.createEntityManagerFactory("inventory-unit");
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to create EntityManagerFactory", e);
                    }
                }
            }
        }
        return entityManagerFactory;
    }

    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            synchronized (DatabaseManager.class) {
                if (sessionFactory == null) {
                    try {
                        sessionFactory = new Configuration()
                                .configure("hibernate.cfg.xml")
                                .buildSessionFactory();
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to create SessionFactory", e);
                    }
                }
            }
        }
        return sessionFactory;
    }

    public static void shutdown() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}