package br.com.clinicaMedica.demo.infra.persistence.medico;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.Endereco;
import br.com.clinicaMedica.demo.domain.medico.Especialidade;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "TB_MEDICO")
public class MedicoJPA {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String crm;

    private String cpf;

    private String nome;

    private String email;

    private Especialidade especialidade;

    @Embedded
    private Endereco endereco;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private List<ConsultaJPA> consultas = new ArrayList<ConsultaJPA>();

    private boolean ativo;

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public List<ConsultaJPA> getConsultas() {
        return consultas;
    }
}
