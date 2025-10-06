package br.com.clinicaMedica.demo.domain.atendente;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario;
import jakarta.validation.constraints.Email;

public class Atendente {

    public CPF cpf;

    private String nome;

    @Email
    private EmailUsuario emailUsuario;

    public Atendente(CPF cpf, String nome, EmailUsuario emailUsuario) {
        this.cpf = cpf;
        this.nome = nome;
        this.emailUsuario = emailUsuario;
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

}
