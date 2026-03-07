package iba.model;

import jakarta.persistence.*;
import java.util.HashSet; // Importação necessária
import java.util.Set;     // Importação necessária
import java.util.List;    // Mantida se for usada em outros métodos ou construtores

@Entity
public class Aluno {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Chave primária
    
    @Column(unique = true, nullable = false)
    private String registro;
    
    private String nome;
    private String periodo;
    
    // Relacionamento ManyToOne com Curso
    @ManyToOne(fetch = FetchType.EAGER)  
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;
    
    // Relacionamento OneToMany com Nota.
    // MUDANÇA CRÍTICA: Trocado de List para Set para impor unicidade 
    // com base no equals/hashCode implementado em Nota.java.
    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private Set<Nota> notas = new HashSet<>(); // Inicializado com HashSet

    // Construtor obrigatório para JPA (sem argumentos)
    public Aluno() {}

    // Construtor completo: alterado List para Set
    public Aluno(String nome, String registro, Curso curso, String periodo, Set<Nota> notas) {
        this.nome = nome;
        this.registro = registro;
        this.curso = curso;
        this.periodo = periodo;
        this.notas = notas;
    }
    
    // Construtor que aceita List (para compatibilidade, se necessário, mas o Set é o atributo principal)
    // Opcional: manter se a API externa exigir List, mas converte para Set.
    public Aluno(String nome, String registro, Curso curso, String periodo, List<Nota> notas) {
        this(nome, registro, curso, periodo);
        if (notas != null) {
            this.notas.addAll(notas);
        }
    }
    
    // Construtor simplificado (opcional)
    public Aluno(String nome, String registro, Curso curso, String periodo) {
        this.nome = nome;
        this.registro = registro;
        this.curso = curso;
        this.periodo = periodo;
    }

    // --- Getters e Setters ---
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    // MUDANÇA AQUI: Retorna Set<Nota>
    public Set<Nota> getNotas() {
        return notas;
    }

    // MUDANÇA AQUI: Recebe Set<Nota>
    public void setNotas(Set<Nota> notas) {
        this.notas = notas;
    }
    
    // Método para exibir o nome do aluno em ComboBoxes, se necessário
    @Override
    public String toString() {
        return nome + " (" + registro + ")";
    }
    
    // Opcional, mas recomendado: Adicionar um método helper para adicionar/remover nota
    // para garantir a integridade da associação bidirecional, caso use operações DAO separadas.
    public void adicionarNota(Nota nota) {
        this.notas.add(nota);
        nota.setAluno(this);
    }
}