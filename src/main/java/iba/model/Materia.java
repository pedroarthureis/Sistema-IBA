package iba.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set; // Importado para usar Set

@Entity
public class Materia {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    
    @Column(unique = true, nullable = false)
    private String codigo;
    
    // CORREÇÃO 1: Relacionamento OneToMany com Nota
    // CascadeType.ALL e orphanRemoval=true: CRUCIAIS para que as Notas sejam deletadas 
    // automaticamente quando a Materia for deletada.
    @OneToMany(mappedBy = "materia", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Nota> notas = new HashSet<>();
    
    // CORREÇÃO 2 (OPCIONAL, mas recomendada): Lado inverso do ManyToMany com Curso
    // Mapeado pelo atributo 'materias' na classe Curso.
    // Não usamos CascadeType.REMOVE aqui, pois deletar uma Materia não deve deletar um Curso.
    @ManyToMany(mappedBy = "materias", fetch = FetchType.LAZY)
    private Set<Curso> cursos = new HashSet<>();

    // Construtor obrigatório para JPA
    public Materia() {}
    
    public Materia(String nome, String codigo) {
        this.nome = nome;
        this.codigo = codigo;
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    // NOVOS GETTERS E SETTERS
    public Set<Nota> getNotas() {
        return notas;
    }

    public void setNotas(Set<Nota> notas) {
        this.notas = notas;
    }
    
    public Set<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(Set<Curso> cursos) {
        this.cursos = cursos;
    }
    
    @Override
    public String toString() {
        return nome + " (" + codigo + ")";
    }
}