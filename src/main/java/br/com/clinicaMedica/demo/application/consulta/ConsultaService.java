package br.com.clinicaMedica.demo.application.consulta;

import br.com.clinicaMedica.demo.domain.consulta.Consulta;
import br.com.clinicaMedica.demo.domain.medico.Medico;
import br.com.clinicaMedica.demo.domain.paciente.Paciente;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaRepository;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoRepository;
import br.com.clinicaMedica.demo.infra.persistence.paciente.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final ConsultaMapper consultaMapper;

    public Consulta agendarConsulta(LocalDateTime dataHora, UUID pacienteId, UUID medicoId) {
        var pacienteJpa = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));
        var medicoJpa = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado"));

//        var consulta = new Consulta(pacienteJpa, medicoJpa, dataHora);

        return null;
    }
}
