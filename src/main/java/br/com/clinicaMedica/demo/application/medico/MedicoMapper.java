package br.com.clinicaMedica.demo.application.medico;

import br.com.clinicaMedica.demo.domain.medico.Medico;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoJPA;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MedicoMapper {

    @Mapping(target = "cpf", source = "cpf.numero")
    @Mapping(target = "email", source = "emailUsuario.email")
    MedicoJPA dominioParaMedicoJpa(Medico medico);

    @Mapping(target = "cpf", expression = "java(new br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF(medicoJpa.getCpf()))")
    @Mapping(target = "emailUsuario", expression = "java(new br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario(medicoJpa.getEmail()))")
    @Mapping(target = "consultas", ignore = true)
    @Mapping(target = "id", ignore = true)
    Medico medicoJpaParaDominio(MedicoJPA medico);

}
