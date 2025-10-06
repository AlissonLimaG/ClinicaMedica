package br.com.clinicaMedica.demo.application.consulta;

import br.com.clinicaMedica.demo.domain.consulta.Consulta;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConsultaMapper {

    ConsultaJPA dominioParaConsultaJPA(Consulta consulta);
    Consulta consultaJpaParaDominio(ConsultaJPA consulta);
}
