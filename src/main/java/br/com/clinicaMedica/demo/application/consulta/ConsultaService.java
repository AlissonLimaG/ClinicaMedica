package br.com.clinicaMedica.demo.application.consulta;

import br.com.clinicaMedica.demo.application.medico.MedicoMapper;
import br.com.clinicaMedica.demo.application.paciente.PacienteMapper;
import br.com.clinicaMedica.demo.domain.consulta.Consulta;
import br.com.clinicaMedica.demo.domain.medico.Medico;
import br.com.clinicaMedica.demo.domain.paciente.Paciente;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJpaRepository;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoJPA;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoRepository;
import br.com.clinicaMedica.demo.infra.persistence.paciente.PacienteJPA;
import br.com.clinicaMedica.demo.infra.persistence.paciente.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ConsultaService {

    private final ConsultaJpaRepository consultaJpaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final ConsultaMapper consultaMapper;
    private final MedicoMapper medicoMapper;
    private final PacienteMapper pacienteMapper;

    public ConsultaService(ConsultaJpaRepository consultaJpaRepository,
                           PacienteRepository pacienteRepository,
                           MedicoRepository medicoRepository,
                           ConsultaMapper consultaMapper,
                           MedicoMapper medicoMapper,
                           PacienteMapper pacienteMapper) {
        this.consultaJpaRepository = consultaJpaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.consultaMapper = consultaMapper;
        this.medicoMapper = medicoMapper;
        this.pacienteMapper = pacienteMapper;
    }

    public List<ListarConsultasDTO> listarConsultas() {
        var consultas = consultaJpaRepository.findAll();
        return consultaMapper.consultasJpaParaListarConsultasDTO(consultas);
    }

    @Transactional
    public Consulta agendarConsulta(LocalDateTime dataHora, UUID pacienteId, UUID medicoId) {
        PacienteJPA pacienteJpa = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));
        MedicoJPA medicoJpa = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado"));

        Paciente paciente = pacienteMapper.pacienteJpaParaDominio(pacienteJpa);
        List<Consulta> consultasPaciente = consultaJpaRepository.findByPacienteId(pacienteId)
                .stream()
                .map(c -> new Consulta(null, null, c.getDataHora(), c.getStatusConsulta()))
                .toList();
        paciente.setConsultas(consultasPaciente);

        Medico medico =  medicoMapper.medicoJpaParaDominio(medicoJpa);
        List<Consulta> consultasMedico = consultaJpaRepository.findByMedicoId(medicoId)
                .stream()
                .map(c -> new Consulta(null, null, c.getDataHora(), c.getStatusConsulta()))
                .toList();
        medico.setConsultas(consultasMedico);

        Consulta consulta = new Consulta(paciente, medico, dataHora);

        ConsultaJPA novaConsulta = new ConsultaJPA(pacienteJpa, medicoJpa, dataHora);
        ConsultaJPA consultaCriada = consultaJpaRepository.save(novaConsulta);


        return consultaMapper.consultaJpaParaDominio(novaConsulta);
    }
}
