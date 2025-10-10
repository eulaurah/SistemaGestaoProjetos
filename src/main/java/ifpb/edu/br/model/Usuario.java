package ifpb.edu.br.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;

    @ManyToMany(mappedBy = "membros") // referenciando Projeto.membros
    private Set<Projeto> projetos = new HashSet<>();

    @OneToMany(mappedBy = "responsavel")
    private Set<Tarefa> tarefas = new HashSet<>();

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Set<Projeto> getProjetos() { return projetos; }
    public void setProjetos(Set<Projeto> projetos) { this.projetos = projetos; }
    public Set<Tarefa> getTarefas() { return tarefas; }
    public void setTarefas(Set<Tarefa> tarefas) { this.tarefas = tarefas; }
}
