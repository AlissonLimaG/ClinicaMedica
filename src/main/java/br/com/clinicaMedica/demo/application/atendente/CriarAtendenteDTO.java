package br.com.clinicaMedica.demo.application.atendente;


import jakarta.validation.constraints.Email;

public record CriarAtendenteDTO(
        String nome,
        String cpf,
        @Email(message = "Email inválido") String email
) {
}
