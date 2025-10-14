package br.com.clinicaMedica.demo.application.consulta;

import br.com.clinicaMedica.demo.application.medico.MedicoMapper;
import br.com.clinicaMedica.demo.application.paciente.PacienteMapper;
import br.com.clinicaMedica.demo.domain.consulta.Consulta;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {MedicoMapper.class, PacienteMapper.class})
public interface ConsultaMapper {


    ConsultaJPA dominioParaConsultaJPA(Consulta consulta);

    Consulta consultaJpaParaDominio(ConsultaJPA consulta);

    List<ListarConsultasDTO> consultasJpaParaListarConsultasDTO(List<ConsultaJPA> consultas);

    @Mapping(target = "medico", source = "medico.nome")
    @Mapping(target = "paciente", source = "paciente.nome")
    @Mapping(target = "status", source = "statusConsulta")
    ListarConsultasDTO consultaJpaParaListarDTO(ConsultaJPA consulta);
}
