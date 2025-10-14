package br.com.clinicaMedica.demo.infra.persistence.consulta;

import br.com.clinicaMedica.demo.domain.consulta.StatusConsulta;
import br.com.clinicaMedica.demo.domain.paciente.Paciente;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoJPA;
import br.com.clinicaMedica.demo.infra.persistence.paciente.PacienteJPA;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity(name = "TB_CONSULTA")
public class ConsultaJPA {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "id_paciente")
    private PacienteJPA paciente;

    @ManyToOne
    @JoinColumn(name = "id_medico")
    private MedicoJPA medico;

    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    private StatusConsulta statusConsulta;

    public ConsultaJPA() {
    }

    public ConsultaJPA(PacienteJPA paciente, MedicoJPA medico, LocalDateTime dataHora) {
        setPaciente(paciente);
        setMedico(medico);
        setDataHora(dataHora);
        setStatusConsulta(StatusConsulta.AGENDADO);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public PacienteJPA getPaciente() {
        return paciente;
    }

    public void setPaciente(PacienteJPA paciente) {
        this.paciente = paciente;
    }

    public MedicoJPA getMedico() {
        return medico;
    }

    public void setMedico(MedicoJPA medico) {
        this.medico = medico;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusConsulta getStatusConsulta() {
        return statusConsulta;
    }

    public void setStatusConsulta(StatusConsulta statusConsulta) {
        this.statusConsulta = statusConsulta;
    }
}
