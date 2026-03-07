package iba.controller;

import iba.dao.GenericoDAO;
import iba.model.Professor;
import java.util.List;

public class ProfessorController {
    
    private static final GenericoDAO<Professor, Long> professorDAO = new GenericoDAO<>(Professor.class);

    public static List<Professor> getProfessores() {
        return professorDAO.buscarTodos();
    }

    public static void adicionar(Professor p) {
        professorDAO.salvar(p);
    }
    
    public static void atualizar(Professor p) {
        professorDAO.salvar(p);
    }

    // Mudar o parâmetro para Long id
    public static void remover(Long id) {
        professorDAO.remover(id); 
    }
}