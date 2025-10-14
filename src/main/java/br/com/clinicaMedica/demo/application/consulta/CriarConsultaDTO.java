package br.com.clinicaMedica.demo.application.consulta;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record CriarConsultaDTO(
        @NotNull(message = "Deve informar a data e hora da consulta.") @JsonFormat(pattern = "dd/MM/yyyy HH:mm") LocalDateTime dataHora,
        @NotNull(message = "Deve informar o identificador do paciente.") UUID pacienteId,
        @NotNull(message = "Deve informar o identificador do médico.") UUID medicoId
) {
}
