package br.com.clinicaMedica.demo;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.Endereco;
import br.com.clinicaMedica.demo.domain.medico.Especialidade;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJpaRepository;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoJPA;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoRepository;
import br.com.clinicaMedica.demo.infra.persistence.paciente.PacienteJPA;
import br.com.clinicaMedica.demo.infra.persistence.paciente.PacienteRepository;
import br.com.clinicaMedica.demo.domain.consulta.StatusConsulta;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.time.Month;

@Configuration
public class Init implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    private final ConsultaJpaRepository consultaJpaRepository;

    public Init(MedicoRepository medicoRepository, PacienteRepository pacienteRepository, ConsultaJpaRepository consultaJpaRepository) {
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
        this.consultaJpaRepository = consultaJpaRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // Criando endereços
        var endereco1 = new Endereco();
        endereco1.setNumero(123);
        endereco1.setBairro("Centro");
        endereco1.setCidade("São Paulo");
        endereco1.setEstado("SP");
        endereco1.setCep("01000-000");

        var endereco2 = new Endereco();
        endereco2.setNumero(456);
        endereco2.setBairro("Vila Madalena");
        endereco2.setCidade("São Paulo");
        endereco2.setEstado("SP");
        endereco2.setCep("05433-100");

        var endereco3 = new Endereco();
        endereco3.setNumero(789);
        endereco3.setBairro("Copacabana");
        endereco3.setCidade("Rio de Janeiro");
        endereco3.setEstado("RJ");
        endereco3.setCep("22070-900");

        // Criando 2 médicos com CRM válido (formato: 4-6 dígitos/UF)
        var medico1 = new MedicoJPA();
        medico1.setNome("Dr. João Silva");
        medico1.setCrm("123456/SP"); // CRM válido
        medico1.setCpf("395.923.330-25"); // CPF válido
        medico1.setEspecialidade(Especialidade.CARDIOLOGISTA);
        medico1.setEmail("joao.silva@clinica.com");
        medico1.setEndereco(endereco1);
        medico1.setAtivo(true);

        var medico2 = new MedicoJPA();
        medico2.setNome("Dra. Maria Santos");
        medico2.setCrm("98765/RJ"); // CRM válido
        medico2.setCpf("123.456.789-10"); // CPF válido
        medico2.setEspecialidade(Especialidade.PEDIATRA);
        medico2.setEmail("maria.santos@clinica.com");
        medico2.setEndereco(endereco2);
        medico2.setAtivo(true);

        // Criando 5 pacientes com CPF válido (formato: 000.000.000-00)
        var paciente1 = new PacienteJPA();
        paciente1.setCpf("237.671.740-06"); // CPF válido
        paciente1.setNome("Ana Costa");
        paciente1.setEmail("ana.costa@email.com");
        paciente1.setEndereco(endereco1);

        var paciente2 = new PacienteJPA();
        paciente2.setCpf("111.222.333-44"); // CPF válido
        paciente2.setNome("Carlos Silva");
        paciente2.setEmail("carlos.silva@email.com");
        paciente2.setEndereco(endereco2);

        var paciente3 = new PacienteJPA();
        paciente3.setCpf("555.666.777-88"); // CPF válido
        paciente3.setNome("Fernanda Lima");
        paciente3.setEmail("fernanda.lima@email.com");
        paciente3.setEndereco(endereco3);

        var paciente4 = new PacienteJPA();
        paciente4.setCpf("999.888.777-66"); // CPF válido
        paciente4.setNome("Roberto Santos");
        paciente4.setEmail("roberto.santos@email.com");
        paciente4.setEndereco(endereco1);

        var paciente5 = new PacienteJPA();
        paciente5.setCpf("123.987.654-32"); // CPF válido
        paciente5.setNome("Juliana Oliveira");
        paciente5.setEmail("juliana.oliveira@email.com");
        paciente5.setEndereco(endereco2);

        // Salvando médicos e pacientes primeiro
        medicoRepository.save(medico1);
        medicoRepository.save(medico2);

        pacienteRepository.save(paciente1);
        pacienteRepository.save(paciente2);
        pacienteRepository.save(paciente3);
        pacienteRepository.save(paciente4);
        pacienteRepository.save(paciente5);

        // Criando 2 consultas respeitando as validações:
        // - Data/hora futura
        // - Horário entre 7h e 17h30
        // - Não no domingo

        var consulta1 = new ConsultaJPA();
        consulta1.setPaciente(paciente1);
        consulta1.setMedico(medico1);
        consulta1.setDataHora(LocalDateTime.of(2025, Month.OCTOBER, 16, 10, 30)); // Quinta-feira às 10:30
        consulta1.setStatusConsulta(StatusConsulta.AGENDADO);

        var consulta2 = new ConsultaJPA();
        consulta2.setPaciente(paciente2);
        consulta2.setMedico(medico2);
        consulta2.setDataHora(LocalDateTime.of(2025, Month.OCTOBER, 17, 14, 0)); // Sexta-feira às 14:00
        consulta2.setStatusConsulta(StatusConsulta.AGENDADO);

        consultaJpaRepository.save(consulta1);
        consultaJpaRepository.save(consulta2);

        System.out.println("Dados de teste criados com sucesso!");
        System.out.println("2 médicos, 5 pacientes e 2 consultas foram inseridos no banco de dados.");
    }
}
