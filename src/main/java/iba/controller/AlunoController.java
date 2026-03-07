package iba.controller;

import iba.dao.GenericoDAO;
import iba.model.Aluno;
import iba.model.Materia;
import iba.model.Nota;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import iba.util.JpaUtil; 
import java.util.List;

public class AlunoController {
    
    // Instâncias do DAO
    private static final GenericoDAO<Aluno, Long> alunoDAO = new GenericoDAO<>(Aluno.class);

    // --- Métodos de CRUD BÁSICO ---
    public static List<Aluno> getAlunos() {
        return alunoDAO.buscarTodos(); // Busca no banco
    }

    public static void adicionarAluno(Aluno aluno) {
        alunoDAO.salvar(aluno); // Salva no banco
    }

    public static void atualizarAluno(Aluno alunoAtualizado) {
         alunoDAO.salvar(alunoAtualizado);
    }

    public static void removerAluno(Long id) {
        alunoDAO.remover(id);
    }
    
    // --- Métodos de BUSCA CUSTOMIZADA ---
    
    // NOVO MÉTODO: Essencial para sincronizar o estado da View com o Banco
    public static Aluno getAlunoPorId(Long id) {
        return alunoDAO.buscarPorId(id);
    }

    public static Aluno getAlunoPorRegistro(String registro) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            // JPQL para buscar por campo unique
            return em.createQuery("SELECT a FROM Aluno a WHERE a.registro = :registro", Aluno.class)
                     .setParameter("registro", registro)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null; 
        } finally {
            em.close();
        }
    }
    
    // --- Lógica de Notas (Refatorada) ---
    // ... (restante dos métodos do Controller)
    
    public static void adicionarNota(Aluno aluno, Nota novaNota) {
        // Assume que a nota já tem a referência correta ao Aluno e Matéria
        aluno.getNotas().add(novaNota); 
        alunoDAO.salvar(aluno); // Salva o Aluno, que sincroniza a lista de Notas
    }
    
    public static void atualizarNota(Aluno aluno, Nota notaAtualizada) {
        alunoDAO.salvar(aluno); 
    }
    
    public static List<Materia> getMateriasDoAluno(String registroAluno) {
        Aluno aluno = getAlunoPorRegistro(registroAluno);
        if (aluno != null && aluno.getCurso() != null) {
            return aluno.getCurso().getMaterias();
        }
        return List.of(); 
    }
}