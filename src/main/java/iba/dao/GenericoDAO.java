package iba.dao;

import iba.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class GenericoDAO<T, ID> {
    
    private final Class<T> entityClass;

    public GenericoDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    /** Salva ou atualiza uma entidade. */
    public T salvar(T entity) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            // merge() é usado para salvar (se novo) ou atualizar (se já existir)
            T result = em.merge(entity); 
            tx.commit();
            return result;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Erro ao salvar/atualizar " + entityClass.getSimpleName(), e);
        } finally {
            em.close();
        }
    }

    /** Remove uma entidade pelo ID. */
    public void remover(ID id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T entity = em.find(entityClass, id);
            if (entity != null) {
                em.remove(entity);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Erro ao remover " + entityClass.getSimpleName(), e);
        } finally {
            em.close();
        }
    }

    /** Busca uma entidade pelo ID. */
    public T buscarPorId(ID id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(entityClass, id);
        } finally {
            em.close();
        }
    }

    /** Busca todas as entidades. */
    public List<T> buscarTodos() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            String query = "SELECT e FROM " + entityClass.getSimpleName() + " e";
            return em.createQuery(query, entityClass).getResultList();
        } finally {
            em.close();
        }
    }
}