package br.com.clinicaMedica.demo.domain.medico;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.Endereco;
import br.com.clinicaMedica.demo.domain.consulta.Consulta;
import br.com.clinicaMedica.demo.domain.consulta.StatusConsulta;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Medico {

    private String crm;

    private CPF cpf;

    private String nome;

    private EmailUsuario emailUsuario;

    private Especialidade especialidade;

    private Endereco endereco;

    @JsonIgnore
    private List<Consulta> consultas =  new ArrayList<>();

    private boolean ativo;

    public Medico(String crm, String nome, Especialidade especialidade, Endereco endereco) {
        setCrm(crm);
        setNome(nome);
        setEspecialidade(especialidade);
        setEndereco(endereco);
        setAtivo(true);
    }

    public boolean estaDisposnivel(LocalDateTime dataHora) {
        if( consultas.isEmpty()) return true;

        return consultas.stream()
                .noneMatch(consulta -> consulta.getStatusConsulta() == StatusConsulta.AGENDADO &&
                        consulta.getDataHora().isEqual(dataHora));
    }

    public void desligarMedico() {
        if (!isAtivo()) {
            throw new RuntimeException("Médico já desligado");
        }
        setAtivo(false);
    }

    public void setCrm(String crm) {
        if (!crm.matches("\\d{4,6}/[A-Z]{2}")) {
            throw new IllegalArgumentException("CRM inválido");
        }
        this.crm = crm;
    }

    public String getCrm() {
        return crm;
    }

    public CPF getCpf() {
        return cpf;
    }

    public void setCpf(CPF cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public EmailUsuario getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(EmailUsuario emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }
}
