package iba.controller;

import iba.dao.GenericoDAO;
import iba.model.Curso;
import iba.model.Materia; // Necessário para a limpeza ManyToMany
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction; // Necessário para transações customizadas
import jakarta.persistence.NoResultException;
import iba.util.JpaUtil;
import java.util.List;

public class CursoController {
    
    // O DAO gerencia as operações CRUD para a entidade Curso
    private static final GenericoDAO<Curso, Long> cursoDAO = new GenericoDAO<>(Curso.class);

    // Retorna todos os cursos do banco de dados
    public static List<Curso> getCursos() {
        return cursoDAO.buscarTodos();
    }

    // Adiciona ou atualiza um curso no banco de dados
    public static void adicionarCurso(Curso curso) {
        cursoDAO.salvar(curso);
    }
    
    // Busca um curso pelo ID (usado principalmente para atualização)
    public static Curso getCursoPorId(Long id) {
        return cursoDAO.buscarPorId(id);
    }

    // Busca um curso pelo nome (Customizada)
    public static Curso getCursoPorNome(String nome) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            // JPQL para buscar por nome
            return em.createQuery("SELECT c FROM Curso c WHERE c.nome = :nome", Curso.class)
                     .setParameter("nome", nome)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null; 
        } finally {
            em.close();
        }
    }

    /**
     * Remove um curso pelo seu ID.
     * Restringe a exclusão se houver alunos vinculados e limpa as associações com Matérias.
     */
    public static void removerCurso(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            
            // 1. Busca o Curso (usamos find para que o relacionamento Lazy com Alunos/Materias funcione)
            Curso curso = em.find(Curso.class, id);
            
            if (curso != null) {
                // 2. VERIFICAÇÃO CRÍTICA: Se houver alunos, bloqueia a exclusão.
                if (curso.getAlunos() != null && !curso.getAlunos().isEmpty()) {
                    throw new IllegalStateException("O curso possui alunos vinculados e não pode ser excluído.");
                }
                
                // 3. LIMPEZA: Remove o relacionamento ManyToMany com Matérias
                // O JPA/Hibernate DEVE limpar a tabela curso_materia automaticamente 
                // quando a coleção de Materias for esvaziada.
                if (curso.getMaterias() != null) {
                    // Remove o curso de cada Matéria (para o lado reverso, se necessário)
                    for (Materia materia : curso.getMaterias()) {
                        materia.getCursos().remove(curso); // Assume que Materia.java tem getCursos()
                        em.merge(materia); // Persiste a alteração no lado Materia
                    }
                    // Limpa a coleção do Curso (lado dono da relação) para limpar a tabela intermediária
                    curso.getMaterias().clear();
                }

                // 4. Exclui o curso.
                em.remove(curso);
            }
            
            tx.commit();
        } catch (IllegalStateException e) {
            if (tx.isActive()) tx.rollback();
            // Lança exceção de restrição para ser tratada pela View
            throw new RuntimeException("Restrição de Exclusão: " + e.getMessage(), e);
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Erro ao remover o curso.", e);
        } finally {
            em.close();
        }
    }
}