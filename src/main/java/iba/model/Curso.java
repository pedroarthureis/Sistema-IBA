package iba.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.Set; // Preferível Set para coleções OneToMany/ManyToMany

@Entity
public class Curso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    
    // NOVO RELACIONAMENTO CRÍTICO: Mapeamento reverso para Aluno.
    //mappedBy: Diz ao JPA para usar a coluna 'curso_id' que está em Aluno.java
    //fetch = FetchType.LAZY: Usamos LAZY aqui para não carregar todos os alunos desnecessariamente.
    //Opcional: Se a exclusão fosse permitida, precisaríamos de orphanRemoval=true ou CascadeType.REMOVE
    @OneToMany(mappedBy = "curso", fetch = FetchType.LAZY)
    private Set<Aluno> alunos; // Usamos Set para garantir unicidade, se necessário. Se usar List, mude o import.

    // Relacionamento ManyToMany.
    // fetch = FetchType.EAGER: Carrega as matérias junto com o curso.
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "curso_materia",
        joinColumns = @JoinColumn(name = "curso_id"),
        inverseJoinColumns = @JoinColumn(name = "materia_id")
    )
    private List<Materia> materias;

    // Construtor obrigatório para JPA
    public Curso() {}
    
    public Curso(String nome, List<Materia> materias) {
        this.nome = nome;
        this.materias = materias;
    }
    
    // --- Getters e Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return this.nome;
    }

    public List<Materia> getMaterias() {
        return this.materias;
    }
    
    // NOVO GETTER: Para listar os alunos, se necessário.
    public Set<Aluno> getAlunos() {
        return alunos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }
    
    // NOVO SETTER:
    public void setAlunos(Set<Aluno> alunos) {
        this.alunos = alunos;
    }
    
    @Override
    public String toString() {
        return nome;
    }
}