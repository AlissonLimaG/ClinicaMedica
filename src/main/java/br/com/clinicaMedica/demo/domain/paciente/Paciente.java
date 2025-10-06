package br.com.clinicaMedica.demo.domain.paciente;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.Endereco;
import br.com.clinicaMedica.demo.domain.consulta.Consulta;

import java.time.LocalDateTime;
import java.util.List;

public class Paciente {

    private CPF cpf;

    private String nome;

    private EmailUsuario emailUsuario;

    private Endereco endereco;

    private List<Consulta> consultas;

    public Paciente(CPF cpf, String nome, EmailUsuario emailUsuario, Endereco endereco) {
        this.setCpf(cpf);
        this.setNome(nome);
        this.setEmail(emailUsuario);
        this.setEndereco(endereco);
    }

    public boolean estaDisponivel(LocalDateTime dataHora){
        if( consultas == null) return true;
        var disponivel = consultas.stream()
                .filter(consulta -> consulta.getDataHora().isEqual(dataHora))
                .findFirst();

        return disponivel.isEmpty();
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

    public EmailUsuario getEmail() {
        return emailUsuario;
    }

    public void setEmail(EmailUsuario emailUsuario) {
        this.emailUsuario = emailUsuario;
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
