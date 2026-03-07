package iba.view;

import iba.controller.ProfessorController;
import iba.model.Professor;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.FlowLayout;

public class ProfessorPanel extends javax.swing.JPanel { // Alterado para javax.swing.JPanel

    // VARIÁVEIS DE INSTÂNCIA
    private DefaultTableModel modelo;
    private MainFrame mainFrame; // Referência da MainFrame para navegação
    
    // Os componentes visuais (tabela, scroll, botões, painéis) serão declarados no final do arquivo pelo NetBeans.
    
    // Constantes para as colunas da tabela
    private static final int ID_COL_INDEX = 0;
    private static final Object[] COLUNAS = {"ID", "Nome", "CPF", "Área"};

    public ProfessorPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        // 1. Inicializa os componentes visuais.
        initComponents();
        
        // 2. Lógica PÓS-INICIALIZAÇÃO (Configuração da Tabela e Listeners)
        
        // Inicializa o modelo da tabela e atribui à 'tabela' (variável gerada)
        modelo = new DefaultTableModel(COLUNAS, 0); 
        tabela.setModel(modelo); // 'tabela' deve ser um componente válido agora.
        
        // Configuração para esconder a coluna ID (coluna 0)
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMaxWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMinWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setPreferredWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setResizable(false);
        
        // Adiciona Listeners
        btnAdicionar.addActionListener(e -> adicionarProfessor());
        btnRemover.addActionListener(e -> removerProfessor());
        btnVoltar.addActionListener(e -> mainFrame.voltarAoMenuPrincipal());
        
        // Carrega a tabela
        carregarTabela();
    }

    /**
     * Este método é chamado de dentro do construtor para inicializar o formulário.
     * WARNING: Não modifique este código. O conteúdo deste método é sempre regenerado pelo Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonPanel = new javax.swing.JPanel();
        btnAdicionar = new javax.swing.JButton();
        btnRemover = new javax.swing.JButton();
        scroll = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        buttonPanel1 = new javax.swing.JPanel();
        btnVoltar = new javax.swing.JButton();

        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.Y_AXIS));

        buttonPanel.setBackground(new java.awt.Color(51, 51, 51));

        btnAdicionar.setBackground(new java.awt.Color(81, 81, 81));
        btnAdicionar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAdicionar.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionar.setText("Adicionar Professor");
        buttonPanel.add(btnAdicionar);

        btnRemover.setBackground(new java.awt.Color(255, 0, 0));
        btnRemover.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnRemover.setForeground(new java.awt.Color(255, 255, 255));
        btnRemover.setText("Remover Professor");
        buttonPanel.add(btnRemover);

        add(buttonPanel);

        tabela.setBackground(new java.awt.Color(61, 61, 61));
        tabela.setForeground(new java.awt.Color(255, 255, 255));
        scroll.setViewportView(tabela);

        add(scroll);

        buttonPanel1.setBackground(new java.awt.Color(51, 51, 51));

        btnVoltar.setBackground(new java.awt.Color(102, 0, 0));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar ao Menu Principal");
        buttonPanel1.add(btnVoltar);

        add(buttonPanel1);
    }// </editor-fold>//GEN-END:initComponents

    // MÉTODOS DE LÓGICA DE NEGÓCIO (Seu código original)

    private void carregarTabela() {
        modelo.setRowCount(0); // Limpa a tabela
        List<Professor> lista = ProfessorController.getProfessores();

        // Adiciona cada professor como uma linha, com o ID na primeira coluna (oculta)
        for (Professor p : lista) {
            modelo.addRow(new Object[]{p.getId(), p.getNome(), p.getCpf(), p.getArea()});
        }
    }

    private void removerProfessor() {
        int selected = tabela.getSelectedRow();
        if (selected >= 0) {
            try {
                // Obtém o ID da célula oculta e faz o cast para Long
                Long id = (Long) modelo.getValueAt(selected, ID_COL_INDEX);
                
                ProfessorController.remover(id);
                carregarTabela();
                JOptionPane.showMessageDialog(this, "Professor removido com sucesso!");
            } catch (Exception e) {
                 JOptionPane.showMessageDialog(this, "Erro ao remover professor: " + e.getMessage());
                 e.printStackTrace();
            }
        }
    }

    private void adicionarProfessor() {
        String nome = JOptionPane.showInputDialog(this, "Nome do Professor:");
        String cpf = JOptionPane.showInputDialog(this, "CPF:");
        String area = JOptionPane.showInputDialog(this, "Área de Atuação:");

        if (nome != null && cpf != null && area != null && !nome.isEmpty() && !cpf.isEmpty() && !area.isEmpty()) {
            try {
                Professor p = new Professor(nome, cpf, area);
                ProfessorController.adicionar(p);
                carregarTabela();
                JOptionPane.showMessageDialog(this, "Professor adicionado com sucesso!");
            } catch (Exception e) {
                 JOptionPane.showMessageDialog(this, "Erro ao adicionar professor: " + e.getMessage());
            }
        } else if (nome != null) {
            JOptionPane.showMessageDialog(this, "Todos os campos devem ser preenchidos.");
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnRemover;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JPanel buttonPanel1;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabela;
    // End of variables declaration//GEN-END:variables
}