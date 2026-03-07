package iba.controller;

import iba.dao.GenericoDAO;
import iba.model.Materia;
import iba.model.Curso; // Importação necessária
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction; // Importação necessária
import jakarta.persistence.NoResultException;
import iba.util.JpaUtil;
import java.util.List;

public class MateriaController {
    
    // O DAO gerencia as operações CRUD para a entidade Materia
    private static final GenericoDAO<Materia, Long> materiaDAO = new GenericoDAO<>(Materia.class);

    // Retorna a lista atual de matérias
    public static List<Materia> obterMaterias() {
        return materiaDAO.buscarTodos();
    }

    // Adiciona uma nova matéria
    public static void adicionarMateria(Materia materia) {
        materiaDAO.salvar(materia);
    }

    // Atualiza uma matéria existente
    public static void editarMateria(Materia materiaNova) {
        materiaDAO.salvar(materiaNova);
    }

    /**
     * Remove uma matéria da lista pelo ID, primeiro desvinculando-a de todos os Cursos.
     * Isso é necessário para limpar a tabela curso_materia e evitar ConstraintViolationException.
     */
    public static void removerMateria(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            
            // 1. Busca a Matéria (que carregará os Cursos associados por EAGER/LAZY, mas garantimos com find)
            // Usamos find() para anexar a entidade à sessão
            Materia materia = em.find(Materia.class, id);
            
            if (materia != null) {
                // 2. Desvincula a matéria de todos os Cursos.
                // O .getCursos() foi adicionado na correção de Materia.java
                for (Curso curso : materia.getCursos()) {
                    // Remove a matéria da coleção de matérias do curso.
                    // Isso limpará a linha na tabela curso_materia.
                    curso.getMaterias().remove(materia); 
                    // É necessário persistir a alteração no Curso
                    em.merge(curso);
                }
                
                // 3. Limpa a lista de Cursos da Matéria para evitar problemas de estado
                materia.getCursos().clear();
                
                // 4. Agora que as referências ManyToMany foram removidas, podemos deletar a Matéria.
                // Isso também irá deletar as Notas em cascata (se Materia.java estiver correto).
                em.remove(materia);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            // Importante: Lança a exceção para que o código da View possa tratar.
            throw new RuntimeException("Erro ao remover a matéria: " + e.getMessage(), e); 
        } finally {
            em.close();
        }
        
        // Se a Materia fosse o lado "dono" do ManyToMany, a limpeza seria mais simples.
        // No entanto, como ela não é, a remoção do item filho do pai (Curso) é necessária.
    }
    
    // Busca uma matéria pelo código (Customizada para campo UNIQUE)
    public static Materia getMateriaPorCodigo(String codigo) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            // JPQL para buscar por código
            return em.createQuery("SELECT m FROM Materia m WHERE m.codigo = :codigo", Materia.class)
                     .setParameter("codigo", codigo)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null; 
        } finally {
            em.close();
        }
    }
}