package iba.model;

import jakarta.persistence.*;
import java.util.Objects; // Importação necessária

@Entity
// Adiciona a restrição de unicidade no banco de dados para Aluno e Matéria
@Table(uniqueConstraints = {
    @UniqueConstraint(columnNames = {"aluno_id", "materia_id"})
})
public class Nota {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private double valor;
    
    @ManyToOne(fetch = FetchType.LAZY) // Use LAZY para performance
    @JoinColumn(name = "aluno_id", nullable = false)
    private Aluno aluno;
    
    @ManyToOne(fetch = FetchType.LAZY) // Use LAZY para performance
    @JoinColumn(name = "materia_id", nullable = false)
    private Materia materia;

    // Construtor obrigatório para JPA
    public Nota() {}

    // Construtor para uso na aplicação
    public Nota(Aluno aluno, Materia materia, double valor) {
        this.aluno = aluno;
        this.materia = materia;
        this.valor = valor;
    }
    
    // --- Getters e Setters ---
    // (Manter os métodos Getters e Setters para id, aluno, materia, valor)
    
    // ... Getters e Setters ...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }
    public Materia getMateria() { return this.materia; }
    public void setMateria(Materia materia) { this.materia = materia; }
    public double getValor() { return this.valor; }
    public void setValor(double valor) { this.valor = valor; }
    
    // --- Implementação Crucial para JPA ---
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        // Importante: A comparação deve ser feita baseada na chave de negócio (Aluno e Matéria),
        // e não apenas no ID, pois a entidade pode ser transient.
        if (o == null || getClass() != o.getClass()) return false;
        Nota nota = (Nota) o;
        
        // Verifica se Aluno e Matéria são iguais (unicidade lógica)
        // Usar Objects.equals para lidar com possíveis nulos se a entidade for transient
        return Objects.equals(aluno, nota.aluno) && Objects.equals(materia, nota.materia);
    }

    @Override
    public int hashCode() {
        // Gera um hash baseado em Aluno e Matéria (unicidade lógica)
        return Objects.hash(aluno, materia);
    }
    
    @Override
    public String toString() {
        // Mantive a formatação limpa da resposta anterior
        return this.materia.getCodigo() + "(" + this.valor + ")";
    }
}