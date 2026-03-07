package iba.view;

import iba.controller.AlunoController;
import iba.controller.CursoController;
import iba.model.Aluno;
import iba.model.Curso;
import iba.model.Nota;
import java.util.ArrayList;
import java.util.Collection; // Usado para Collections genéricas
import java.util.List;
import java.util.Set; // Importação necessária para o novo tipo
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.FlowLayout;

public class AlunoPanel extends javax.swing.JPanel {

    // VARIÁVEIS DE INSTÂNCIA QUE DEVEM SER MANTIDAS
    private DefaultTableModel modelo;
    private MainFrame mainFrame; 
    
    // ÍNDICE DA COLUNA OCULTA PARA O ID (Chave Primária)
    private static final int ID_COL_INDEX = 0;
    private static final Object[] COLUNAS = {"ID", "Nome", "Registro", "Período", "Curso", "Notas"};
    
    // Construtor
    public AlunoPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        
        // 1. Inicializa os componentes visuais (O NetBeans irá inicializar 'tabela', 'inputPanel', etc.)
        initComponents();

        // 2. Configurações PÓS-INICIALIZAÇÃO (Lógica manual)
        
        // Inicializa o modelo da tabela e atribui à 'tabela'
        modelo = new DefaultTableModel(COLUNAS, 0);
        tabela.setModel(modelo);
        
        // Esconde a coluna do ID (0)
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMaxWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setMinWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setPreferredWidth(0);
        tabela.getColumnModel().getColumn(ID_COL_INDEX).setResizable(false);
        
        // Adiciona Listeners
        btnAdicionar.addActionListener(e -> adicionarAluno());
        btnRemover.addActionListener(e -> removerAluno());
        btnVoltar.addActionListener(e -> mainFrame.voltarAoMenuPrincipal());

        // Carrega os dados
        carregarCursos();
        carregarTabela();
    }
    
    /**
     * Este método é chamado de dentro do construtor para inicializar o formulário.
     * WARNING: Não modifique este código. O conteúdo deste método é sempre regenerado pelo Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtRegistro = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtPeriodo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        comboCursos = new javax.swing.JComboBox<>();
        btnAdicionar = new javax.swing.JButton();
        btnRemover = new javax.swing.JButton();
        scroll = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        actionPanel = new javax.swing.JPanel();
        btnVoltar = new javax.swing.JButton();

        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.Y_AXIS));

        inputPanel.setBackground(new java.awt.Color(51, 51, 51));
        inputPanel.setMinimumSize(new java.awt.Dimension(600, 30));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Nome:");
        inputPanel.add(jLabel1);

        txtNome.setColumns(15);
        inputPanel.add(txtNome);

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Registro:");
        inputPanel.add(jLabel2);

        txtRegistro.setColumns(10);
        inputPanel.add(txtRegistro);

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Período:");
        inputPanel.add(jLabel3);

        txtPeriodo.setColumns(5);
        inputPanel.add(txtPeriodo);

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Curso:");
        inputPanel.add(jLabel4);

        comboCursos.setBackground(new java.awt.Color(81, 81, 81));
        comboCursos.setForeground(new java.awt.Color(255, 255, 255));
        inputPanel.add(comboCursos);

        btnAdicionar.setBackground(new java.awt.Color(81, 81, 81));
        btnAdicionar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAdicionar.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionar.setText("Adicionar Aluno");
        inputPanel.add(btnAdicionar);

        btnRemover.setBackground(new java.awt.Color(255, 0, 0));
        btnRemover.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnRemover.setForeground(new java.awt.Color(255, 255, 255));
        btnRemover.setText("Remover Aluno");
        inputPanel.add(btnRemover);

        add(inputPanel);

        tabela.setBackground(new java.awt.Color(61, 61, 61));
        tabela.setForeground(new java.awt.Color(255, 255, 255));
        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tabela.setGridColor(new java.awt.Color(51, 51, 51));
        tabela.setInheritsPopupMenu(true);
        tabela.setSelectionForeground(new java.awt.Color(255, 255, 255));
        scroll.setViewportView(tabela);

        add(scroll);

        actionPanel.setBackground(new java.awt.Color(51, 51, 51));

        btnVoltar.setBackground(new java.awt.Color(102, 0, 0));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar ao  Menu Principal");
        actionPanel.add(btnVoltar);

        add(actionPanel);
    }// </editor-fold>//GEN-END:initComponents


    // MÉTODOS DE LÓGICA DE NEGÓCIO (Não protegidos pelo designer)
    private void carregarCursos() {
        comboCursos.removeAllItems();
        try {
            List<Curso> cursos = CursoController.getCursos();
            if (cursos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum curso cadastrado.");
            } else {
                for (Curso c : cursos) {
                    comboCursos.addItem(c);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar cursos: " + e.getMessage());
        }
    }

    private void carregarTabela() {
        if (modelo == null) return;
        modelo.setRowCount(0);
        List<Aluno> lista = AlunoController.getAlunos();

        for (Aluno a : lista) {
            // AQUI ESTÁ O PROBLEMA, mas o método formatarNotas será corrigido para aceitar Set.
            String notasStr = formatarNotas(a.getNotas());
            
            modelo.addRow(new Object[]{
                a.getId(),
                a.getNome(),
                a.getRegistro(),
                a.getPeriodo(),
                a.getCurso().getNome(),
                notasStr
            });
        }
    }

    // CORREÇÃO: Aceita Set<Nota> em vez de List<Nota>
    private String formatarNotas(Set<Nota> notas) {
        if (notas == null || notas.isEmpty()) return "N/A";
        StringBuilder sb = new StringBuilder();
        // O For-Each funciona tanto para List quanto para Set (Collection)
        for (Nota n : notas) {
             sb.append(n.getMateria().getCodigo()).append("(").append(n.getValor()).append("); ");
        }
        return sb.toString();
    }

    private void adicionarAluno() {
        String nome = txtNome.getText();
        String registro = txtRegistro.getText();
        String periodo = txtPeriodo.getText();
        Curso cursoSelecionado = (Curso) comboCursos.getSelectedItem();
        
        if (nome.isEmpty() || registro.isEmpty() || periodo.isEmpty() || cursoSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos e selecione um curso.");
            return;
        }

        try {
            if (AlunoController.getAlunoPorRegistro(registro) != null) {
                 JOptionPane.showMessageDialog(this, "Já existe um aluno com este registro.");
                 return;
            }
            
            // CORREÇÃO: Chamando o construtor simplificado que não exige a lista/set de notas (que deve ser vazio).
            Aluno novoAluno = new Aluno(nome, registro, cursoSelecionado, periodo); 
            
            AlunoController.adicionarAluno(novoAluno);
            JOptionPane.showMessageDialog(this, "Aluno adicionado com sucesso!");
            txtNome.setText("");
            txtRegistro.setText("");
            txtPeriodo.setText("");
            carregarTabela();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar aluno. Detalhes: " + e.getMessage());
        }
    }

    private void removerAluno() {
        int selected = tabela.getSelectedRow();
        if (selected >= 0) {
            try {
                Long id = (Long) modelo.getValueAt(selected, ID_COL_INDEX);
                AlunoController.removerAluno(id);
                carregarTabela();
                JOptionPane.showMessageDialog(this, "Aluno removido com sucesso!");
            } catch (Exception e) {
                 JOptionPane.showMessageDialog(this, "Erro ao remover aluno. Verifique as dependências.");
            }
        }
    }

    // O NetBeans GERA ESTA SEÇÃO AGORA. NUNCA EDITE ESTE BLOCO.
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel actionPanel;
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnRemover;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<Curso> comboCursos;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabela;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPeriodo;
    private javax.swing.JTextField txtRegistro;
    // End of variables declaration//GEN-END:variables
}