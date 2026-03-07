package iba.view;

import iba.controller.CursoController;
import iba.controller.MateriaController;
import iba.model.Curso;
import iba.model.Materia;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.awt.FlowLayout;

// Estende javax.swing.JPanel para usar as funcionalidades do Form Editor
public class CursoPanel extends javax.swing.JPanel {

    // VARIÁVEIS DE INSTÂNCIA
    private DefaultTableModel modelo;            
    private MainFrame mainFrame;                 
    
    // As variáveis de componente serão declaradas no final do arquivo pelo NetBeans.
    
    // Constantes para as colunas
    private static final int ID_COL_INDEX = 0; 
    private static final Object[] COLUNAS = {"ID", "Nome do Curso", "Matérias"};
    
    // Construtor
    public CursoPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        // 1. Inicializa os componentes visuais. O NetBeans preencherá este método.
        initComponents();
        
        // 2. Lógica PÓS-INICIALIZAÇÃO (Configuração da Tabela e Listeners)

        // Inicializa o modelo da tabela e atribui à 'tabela' (variável gerada pelo designer)
        modelo = new DefaultTableModel(COLUNAS, 0); 
        tabela.setModel(modelo); // AGORA 'tabela' DEVE EXISTIR
        
        // Esconde a coluna ID
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMaxWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMinWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setPreferredWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setResizable(false);
        
        // Adiciona Listeners
        btnAdicionar.addActionListener(e -> adicionarCurso());
        btnRemover.addActionListener(e -> removerCurso());
        btnVoltar.addActionListener(e -> mainFrame.voltarAoMenuPrincipal());
        
        // Carrega a tabela
        carregarTabela();
    }

    /**
     * Este método é chamado de dentro do construtor para inicializar o formulário.
     * WARNING: Não modifique este código. O conteúdo deste método é sempre regenerado pelo Form Editor.
     * Este bloco será preenchido pelo NetBeans (Declaração e Layout dos componentes).
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scroll = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        btnAdicionar = new javax.swing.JButton();
        btnRemover = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.Y_AXIS));

        tabela.setBackground(new java.awt.Color(61, 61, 61));
        tabela.setForeground(new java.awt.Color(255, 255, 255));
        scroll.setViewportView(tabela);

        add(scroll);

        buttonPanel.setBackground(new java.awt.Color(51, 51, 51));
        buttonPanel.setForeground(new java.awt.Color(255, 255, 255));

        btnAdicionar.setBackground(new java.awt.Color(81, 81, 81));
        btnAdicionar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAdicionar.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionar.setText("Adicionar Curso");
        buttonPanel.add(btnAdicionar);

        btnRemover.setBackground(new java.awt.Color(255, 0, 0));
        btnRemover.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnRemover.setForeground(new java.awt.Color(255, 255, 255));
        btnRemover.setText("Remover Curso");
        buttonPanel.add(btnRemover);

        btnVoltar.setBackground(new java.awt.Color(102, 0, 0));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar ao Menu Principal");
        buttonPanel.add(btnVoltar);

        add(buttonPanel);
    }// </editor-fold>//GEN-END:initComponents
    
    // MÉTODOS DE LÓGICA DE NEGÓCIO (Seu código original)
    
    private void carregarTabela() {
        modelo.setRowCount(0); // Limpa a tabela
        List<Curso> lista = CursoController.getCursos(); // Busca no banco

        for (Curso curso : lista) {
            // Converte a lista de matérias para uma string exibível
            String materiasStr = curso.getMaterias().stream()
                                        .map(Materia::getNome)
                                        .reduce((n1, n2) -> n1 + ", " + n2)
                                        .orElse("Nenhuma");

            modelo.addRow(new Object[]{
                curso.getId(),  // ID oculto
                curso.getNome(), 
                materiasStr
            });
        }
    }

    // MÉTODO REFATORADO: Remove por ID (Long), não por índice
    private void removerCurso() {
        int selected = tabela.getSelectedRow();
        if (selected >= 0) {
            try {
                // Obtém o ID da célula oculta
                Long id = (Long) modelo.getValueAt(selected, ID_COL_INDEX);
                
                CursoController.removerCurso(id); 
                carregarTabela(); 
                JOptionPane.showMessageDialog(this, "Curso removido com sucesso!");
            } catch (Exception e) {
                 JOptionPane.showMessageDialog(this, "Erro ao remover curso: " + e.getMessage());
                 e.printStackTrace();
            }
        }
    }
    
    private void adicionarCurso() {
        String nome = JOptionPane.showInputDialog(this, "Nome do Curso:");
        if (nome != null && !nome.isEmpty()) {
            List<Materia> materias = new ArrayList<>();
            List<Materia> todasMaterias = MateriaController.obterMaterias(); // Busca todas as matérias no banco

            if (todasMaterias.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Não há matérias cadastradas. Cadastre matérias primeiro.");
                return;
            }

            // Cria o array de nomes para a JList de seleção
            String[] materiasArray = new String[todasMaterias.size()];
            for (int i = 0; i < todasMaterias.size(); i++) {
                materiasArray[i] = todasMaterias.get(i).getNome();
            }

            JList<String> listaMaterias = new JList<>(materiasArray);
            listaMaterias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            JScrollPane scrollPane = new JScrollPane(listaMaterias);
            
            // Diálogo de seleção
            int option = JOptionPane.showConfirmDialog(this, scrollPane, "Selecione as Matérias", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {
                // Adiciona as matérias selecionadas ao curso, usando o objeto Materia completo
                for (int i : listaMaterias.getSelectedIndices()) {
                    materias.add(todasMaterias.get(i));
                }
                
                try {
                    Curso curso = new Curso(nome, materias);
                    CursoController.adicionarCurso(curso); 
                    carregarTabela(); 
                    JOptionPane.showMessageDialog(this, "Curso adicionado com sucesso!");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Erro ao adicionar curso: " + e.getMessage());
                }
            }
        }
    }
    
    // Variáveis que o designer usará para declarar os componentes.
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnRemover;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabela;
    // End of variables declaration//GEN-END:variables
}