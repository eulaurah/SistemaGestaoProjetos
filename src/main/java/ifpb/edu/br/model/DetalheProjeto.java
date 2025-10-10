package ifpb.edu.br.model;

import jakarta.persistence.*;
import ifpb.edu.br.model.enums.*;

@Entity
public class DetalheProjeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double orcamento;
    private String cliente;
    private String gerenteResponsavel;

    @Enumerated(EnumType.STRING)
    private Risco risco;

    @Column(length = 1000)
    private String comentariosAdicionais;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getOrcamento() { return orcamento; }
    public void setOrcamento(Double orcamento) { this.orcamento = orcamento; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getGerenteResponsavel() { return gerenteResponsavel; }
    public void setGerenteResponsavel(String gerenteResponsavel) { this.gerenteResponsavel = gerenteResponsavel; }
    public Risco getRisco() { return risco; }
    public void setRisco(Risco risco) { this.risco = risco; }
    public String getComentariosAdicionais() { return comentariosAdicionais; }
    public void setComentariosAdicionais(String comentariosAdicionais) { this.comentariosAdicionais = comentariosAdicionais; }
}
