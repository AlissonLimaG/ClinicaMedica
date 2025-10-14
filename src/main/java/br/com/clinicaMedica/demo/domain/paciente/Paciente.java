package br.com.clinicaMedica.demo.domain.paciente;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.Endereco;
import br.com.clinicaMedica.demo.domain.consulta.Consulta;
import br.com.clinicaMedica.demo.domain.consulta.StatusConsulta;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Paciente {

    private CPF cpf;

    private String nome;

    private EmailUsuario emailUsuario;

    private Endereco endereco;

    @JsonIgnore
    private List<Consulta> consultas = new ArrayList<>();

    public Paciente(CPF cpf, String nome, EmailUsuario emailUsuario, Endereco endereco) {
        this.setCpf(cpf);
        this.setNome(nome);
        this.setEmailUsuario(emailUsuario);
        this.setEndereco(endereco);
    }

    public boolean estaDisponivel(LocalDateTime dataHora){
        if( consultas.isEmpty()) return true;

        return consultas.stream()
                .noneMatch(consulta -> consulta.getStatusConsulta() == StatusConsulta.AGENDADO &&
                        consulta.getDataHora().isEqual(dataHora));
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

    public void setEmailUsuario(EmailUsuario emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    public EmailUsuario getEmailUsuario() {
        return emailUsuario;
    }

}
