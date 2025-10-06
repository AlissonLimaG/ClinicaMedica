package br.com.clinicaMedica.demo.application.consulta;

import java.time.LocalDateTime;
import java.util.UUID;

public record CriarConsultaDTO(
        LocalDateTime dataHora,
        UUID pacienteId,
        UUID medicoId
) {
}
