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

@Getter
@Setter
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
}
