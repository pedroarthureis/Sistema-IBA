package iba.view;

import iba.controller.MateriaController;
import iba.model.Materia;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.awt.FlowLayout;

public class MateriaPanel extends javax.swing.JPanel { // Alterado para javax.swing.JPanel

    // VARIÁVEIS DE INSTÂNCIA
    private DefaultTableModel modelo;
    private MainFrame mainFrame;
    
    // Os componentes visuais (JTable, JTextField, etc.) serão declarados no final do arquivo pelo NetBeans.

    // Constantes para as colunas
    private static final int ID_COL_INDEX = 0;
    private static final Object[] COLUNAS = {"ID", "Nome da Matéria", "Código"};

    // Construtor
    public MateriaPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        
        // 1. Inicializa os componentes visuais. O NetBeans preencherá este método.
        initComponents();
        
        // 2. Lógica PÓS-INICIALIZAÇÃO (Configuração da Tabela e Listeners)

        // Inicializa o modelo da tabela e atribui à 'tabela'
        modelo = new DefaultTableModel(COLUNAS, 0);
        tabela.setModel(modelo);
        
        // Esconde a coluna ID
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMaxWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMinWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setPreferredWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setResizable(false);

        // Adiciona Listeners
        btnAdicionarMateria.addActionListener(e -> adicionarMateria());
        btnRemoverMateria.addActionListener(e -> removerMateria());
        btnVoltar.addActionListener(e -> mainFrame.voltarAoMenuPrincipal());
        
        // Carrega a tabela
        carregarTabela();
    }
    
    /**
     * Este método é chamado de dentro do construtor para inicializar o formulário.
     * WARNING: Não modifique este código. O conteúdo deste método é sempre regenerado pelo Form Editor.
     * Este bloco é a representação do seu layout original usando BorderLayout.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNomeMateria = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtCodigoMateria = new javax.swing.JTextField();
        btnAdicionarMateria = new javax.swing.JButton();
        btnRemoverMateria = new javax.swing.JButton();
        scroll = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        btnVoltar = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        inputPanel.setBackground(new java.awt.Color(51, 51, 51));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Nome da Matéria:");
        inputPanel.add(jLabel1);

        txtNomeMateria.setColumns(15);
        inputPanel.add(txtNomeMateria);

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Código:");
        inputPanel.add(jLabel2);

        txtCodigoMateria.setColumns(10);
        inputPanel.add(txtCodigoMateria);

        btnAdicionarMateria.setBackground(new java.awt.Color(81, 81, 81));
        btnAdicionarMateria.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAdicionarMateria.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionarMateria.setText("Adicionar Matéria");
        inputPanel.add(btnAdicionarMateria);

        btnRemoverMateria.setBackground(new java.awt.Color(255, 0, 0));
        btnRemoverMateria.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnRemoverMateria.setForeground(new java.awt.Color(255, 255, 255));
        btnRemoverMateria.setText("Remover Matéria");
        inputPanel.add(btnRemoverMateria);

        add(inputPanel, java.awt.BorderLayout.NORTH);

        scroll.setForeground(new java.awt.Color(255, 255, 255));

        tabela.setBackground(new java.awt.Color(61, 61, 61));
        tabela.setForeground(new java.awt.Color(255, 255, 255));
        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tabela.setGridColor(new java.awt.Color(255, 0, 51));
        tabela.setSelectionForeground(new java.awt.Color(255, 255, 255));
        scroll.setViewportView(tabela);

        add(scroll, java.awt.BorderLayout.CENTER);

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        btnVoltar.setBackground(new java.awt.Color(102, 0, 0));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar ao Menu Principal");
        btnVoltar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        jPanel1.add(btnVoltar);

        add(jPanel1, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnVoltarActionPerformed
    
    // MÉTODOS DE LÓGICA DE NEGÓCIO (Seu código original)

    private void carregarTabela() {
        modelo.setRowCount(0);
        List<Materia> lista = MateriaController.obterMaterias();

        for (Materia m : lista) {
            modelo.addRow(new Object[]{m.getId(), m.getNome(), m.getCodigo()});
        }
    }

    private void adicionarMateria() {
        String nome = txtNomeMateria.getText();
        String codigo = txtCodigoMateria.getText();

        if (!nome.isEmpty() && !codigo.isEmpty()) {
            try {
                Materia materia = new Materia(nome, codigo);
                MateriaController.adicionarMateria(materia);
                JOptionPane.showMessageDialog(this, "Matéria adicionada com sucesso!");
                txtNomeMateria.setText("");
                txtCodigoMateria.setText("");
                carregarTabela();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao adicionar matéria: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
        }
    }

    private void removerMateria() {
        int selected = tabela.getSelectedRow();
        if (selected >= 0) {
            try {
                Long id = (Long) modelo.getValueAt(selected, ID_COL_INDEX);
                
                MateriaController.removerMateria(id);
                carregarTabela();
                JOptionPane.showMessageDialog(this, "Matéria removida com sucesso!");
            } catch (Exception e) {
                 JOptionPane.showMessageDialog(this, "Erro ao remover matéria. Verifique se ela não está vinculada a um Curso.");
                 e.printStackTrace();
            }
        }
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarMateria;
    private javax.swing.JButton btnRemoverMateria;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabela;
    private javax.swing.JTextField txtCodigoMateria;
    private javax.swing.JTextField txtNomeMateria;
    // End of variables declaration//GEN-END:variables
}