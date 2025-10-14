package br.com.clinicaMedica.demo.domain.consulta;

import br.com.clinicaMedica.demo.domain.medico.Medico;
import br.com.clinicaMedica.demo.domain.paciente.Paciente;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

public class Consulta {

    private UUID id;

    private Paciente paciente;

    private Medico medico;

    private LocalDateTime dataHora;

    private StatusConsulta statusConsulta;

    public Consulta() {
    }

    public Consulta(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        agendarConsulta(paciente, medico, dataHora);
    }

    public Consulta(Paciente paciente, Medico medico, LocalDateTime dataHora, StatusConsulta statusConsulta) {
        this.paciente = paciente;
        this.medico = medico;
        this.dataHora = dataHora;
        this.statusConsulta = statusConsulta;
    }

    public void agendarConsulta(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        if (!paciente.estaDisponivel(dataHora)) {
            throw new RuntimeException("Paciente com consulta agendada para data e horário indicado");
        }
        if (!medico.estaDisposnivel(dataHora)) {
            throw new RuntimeException("Médico com consulta agendada para data e horário indicado");
        }
        setPaciente(paciente);
        setMedico(medico);
        setDataHora(dataHora);
        setStatusConsulta(StatusConsulta.AGENDADO);
    }

    public void cancelarConsulta() {
        if (statusConsulta == StatusConsulta.CANCELADO) {
            throw new RuntimeException("Consulta já cancelada.");
        }
        setStatusConsulta(StatusConsulta.CANCELADO);
    }

    public void setMedico(Medico medico) {
        if (medico.isAtivo()) {
            this.medico = medico;
        }
    }

    public void setDataHora(LocalDateTime dataHora) {
        if (dataHora == null || dataHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Data e hora da marcação tem que ser futuras.");
        }

        int hora = dataHora.getHour();
        int minutos = dataHora.getMinute();
        if (hora < 7 || (hora > 17) || (hora == 17 && minutos > 30)) {
            throw new IllegalArgumentException("Os horários de consulta devem estar entre 7h e 17h30m.");
        }
        if (dataHora.getDayOfWeek() == java.time.DayOfWeek.SUNDAY) {
            throw new IllegalArgumentException("A consulta não pode ser marcada no domingo.");
        }
        this.dataHora = dataHora;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public StatusConsulta getStatusConsulta() {
        return statusConsulta;
    }

    public void setStatusConsulta(StatusConsulta statusConsulta) {
        this.statusConsulta = statusConsulta;
    }
}
