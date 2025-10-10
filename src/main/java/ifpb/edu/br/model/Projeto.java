package ifpb.edu.br.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import ifpb.edu.br.model.enums.*;

@Entity
public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFimPrevista;

    @Enumerated(EnumType.STRING)
    private StatusProjeto status;

    @OneToMany(mappedBy = "projeto", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Tarefa> tarefas = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "projeto_usuario",
        joinColumns = @JoinColumn(name = "projeto_id"),
        inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    private Set<Usuario> membros = new HashSet<>();

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detalhe_id", referencedColumnName = "id")
    private DetalheProjeto detalhe;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFimPrevista() { return dataFimPrevista; }
    public void setDataFimPrevista(LocalDate dataFimPrevista) { this.dataFimPrevista = dataFimPrevista; }
    public StatusProjeto getStatus() { return status; }
    public void setStatus(StatusProjeto status) { this.status = status; }
    public Set<Tarefa> getTarefas() { return tarefas; }
    public void setTarefas(Set<Tarefa> tarefas) { this.tarefas = tarefas; }
    public Set<Usuario> getMembros() { return membros; }
    public void setMembros(Set<Usuario> membros) { this.membros = membros; }
    public DetalheProjeto getDetalhe() { return detalhe; }
    public void setDetalhe(DetalheProjeto detalhe) { this.detalhe = detalhe; }
}
