package br.com.clinicaMedica.demo.application.consulta;

import java.time.LocalDateTime;

public record ListarConsultasDTO(
        String dataHora,
        String medico,
        String paciente,
        String status
) {
    public ListarConsultasDTO(LocalDateTime dataHora, String medico, String paciente, String status) {
        this(dataHora.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")), medico, paciente, status);
    }
}
