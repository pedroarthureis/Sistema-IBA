package iba.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {
    // Cria a fábrica de entidades usando o nome da Persistence Unit do XML
    private static final EntityManagerFactory FACTORY = 
        Persistence.createEntityManagerFactory("unidadeIBA"); 

    /** Retorna um novo EntityManager para operações de CRUD. */
    public static EntityManager getEntityManager() {
        return FACTORY.createEntityManager();
    }
    
    /** Fecha a fábrica de entidades ao encerrar a aplicação. */
    public static void close() {
        if (FACTORY != null && FACTORY.isOpen()) {
            FACTORY.close();
        }
    }
}