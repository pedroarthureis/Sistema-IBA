package iba.view;

import iba.controller.AlunoController;
import iba.controller.CursoController;
import iba.model.Aluno;
import iba.model.Curso;
import iba.model.Materia;
import iba.model.Nota;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Optional;
import java.util.Set; // Adicionado para GetNotas()

public class NotaPanel extends javax.swing.JPanel {

    // VARIÁVEIS DE INSTÂNCIA (Apenas as variáveis de controle que NÃO são componentes visuais)
    private MainFrame mainFrame;
    // VARIÁVEL PARA MANTER O ALUNO ATUALMENTE SELECIONADO E ATUALIZADO
    private Aluno alunoSelecionado; // Promovido para ser mais gerenciável

    // As variáveis de componente visual (JComboBox, JTextField, JButton, etc.) 
    // AGORA SÃO DECLARADAS APENAS NO BLOCO FINAL GERADO PELO NETBEANS.


    public NotaPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        // 1. Inicializa os componentes visuais.
        initComponents();
        
        // 2. Lógica PÓS-INICIALIZAÇÃO (Carregamento de dados e Listeners)
        
        // Carrega Cursos
        List<Curso> cursos = CursoController.getCursos();
        cursos.forEach(comboCursos::addItem); // comboCursos é acessado aqui
        
        // Adiciona um listener para atualizar Matérias e Alunos ao mudar o Curso
        comboCursos.addActionListener(e -> {
            Curso cursoSelecionado = (Curso) comboCursos.getSelectedItem();
            
            // Limpa ComboBoxes
            comboMaterias.removeAllItems();
            comboAlunos.removeAllItems();
            this.alunoSelecionado = null; // Limpa o aluno de instância

            if (cursoSelecionado != null) {
                // 1. Carrega Matérias do Curso
                // Atenção: Seu Curso.java deve ter getMaterias() retornando List/Set de Materia
                cursoSelecionado.getMaterias().forEach(comboMaterias::addItem);
                
                // 2. Carrega Alunos do Curso (Filtragem na View)
                List<Aluno> todosAlunos = AlunoController.getAlunos();
                todosAlunos.stream()
                           .filter(a -> a.getCurso().getId().equals(cursoSelecionado.getId()))
                           .forEach(comboAlunos::addItem);
            }
        });
        
        // Listener para capturar o alunoSelecionado quando a combo muda
        comboAlunos.addActionListener(e -> {
            this.alunoSelecionado = (Aluno) comboAlunos.getSelectedItem();
        });
        
        // Tenta carregar os dados iniciais
        if (comboCursos.getItemCount() > 0) {
            comboCursos.setSelectedIndex(0); 
        }

        // Listener para Salvar Nota
        btnSalvarNota.addActionListener(e -> {
            try {
                // Usa a variável de instância para garantir que estamos trabalhando com o último estado conhecido
                if (alunoSelecionado == null) {
                    alunoSelecionado = (Aluno) comboAlunos.getSelectedItem();
                }

                Materia materiaSelecionada = (Materia) comboMaterias.getSelectedItem();
                double valor = Double.parseDouble(txtNota.getText());
                
                if (alunoSelecionado == null || materiaSelecionada == null) {
                    JOptionPane.showMessageDialog(this, "Selecione Aluno e Matéria.");
                    return;
                }

                // Lógica de Salvar/Atualizar Nota
                // Note: getNotas() retorna Set<Nota> agora.
                Set<Nota> notasDoAluno = alunoSelecionado.getNotas(); 
                
                Optional<Nota> notaExistenteOpt = notasDoAluno.stream()
                    .filter(n -> n.getMateria().getId().equals(materiaSelecionada.getId()))
                    .findFirst();
                
                if (notaExistenteOpt.isPresent()) {
                    // ATUALIZA:
                    Nota nota = notaExistenteOpt.get();
                    nota.setValor(valor);
                } else {
                    // NOVA: 
                    Nota novaNota = new Nota(alunoSelecionado, materiaSelecionada, valor);
                    alunoSelecionado.getNotas().add(novaNota);
                }
                
                // 1. Salva o Aluno no banco
                AlunoController.atualizarAluno(alunoSelecionado);
                
                // 2. CORREÇÃO CRÍTICA AQUI: Recarrega o Aluno para que a próxima operação
                // encontre a lista de notas atualizada, resolvendo o problema de ter que
                // ir e voltar do menu principal.
                Aluno alunoAtualizado = AlunoController.getAlunoPorId(alunoSelecionado.getId());
                
                // Atualiza a referência de instância e a combo box
                this.alunoSelecionado = alunoAtualizado;
                comboAlunos.setSelectedItem(alunoAtualizado); // Garante que a ComboBox mostra a instância atualizada
                
                JOptionPane.showMessageDialog(this, "Nota salva com sucesso!");
                txtNota.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite um número válido para a nota.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar nota: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        btnVoltar.addActionListener(e -> mainFrame.voltarAoMenuPrincipal());
    }

    /**
     * Este método é chamado de dentro do construtor para inicializar o formulário.
     * WARNING: Não modifique este código. O conteúdo deste método é sempre regenerado pelo Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        comboCursos = new javax.swing.JComboBox();
        jLabel2 = new javax.swing.JLabel();
        comboAlunos = new javax.swing.JComboBox();
        jLabel3 = new javax.swing.JLabel();
        comboMaterias = new javax.swing.JComboBox();
        jLabel4 = new javax.swing.JLabel();
        txtNota = new javax.swing.JTextField();
        btnSalvarNota = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        panel.setBackground(new java.awt.Color(61, 61, 61));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Curso:");
        panel.add(jLabel1);
        panel.add(comboCursos);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Aluno:");
        panel.add(jLabel2);
        panel.add(comboAlunos);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Matéria:");
        panel.add(jLabel3);
        panel.add(comboMaterias);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Nota:");
        panel.add(jLabel4);

        txtNota.setColumns(5);
        panel.add(txtNota);

        btnSalvarNota.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSalvarNota.setText("Salvar Nota");
        panel.add(btnSalvarNota);

        btnVoltar.setBackground(new java.awt.Color(102, 0, 0));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar ao Menu Principal");
        panel.add(btnVoltar);

        add(panel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalvarNota;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox comboAlunos;
    private javax.swing.JComboBox comboCursos;
    private javax.swing.JComboBox comboMaterias;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel panel;
    private javax.swing.JTextField txtNota;
    // End of variables declaration//GEN-END:variables
}