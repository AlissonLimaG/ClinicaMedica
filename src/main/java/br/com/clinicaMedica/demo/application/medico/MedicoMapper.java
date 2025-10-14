package br.com.clinicaMedica.demo.application.medico;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario;
import br.com.clinicaMedica.demo.domain.medico.Medico;
import br.com.clinicaMedica.demo.infra.persistence.medico.MedicoJPA;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface MedicoMapper {

    @Mapping(target = "cpf", source = "cpf.numero")
    @Mapping(target = "email", source = "emailUsuario.email")
    @Mapping(target = "consultas", ignore = true)
    @Mapping(target = "id", ignore = true)
    MedicoJPA dominioParaMedicoJpa(Medico medico);

    @Mapping(target = "cpf", source = "cpf", qualifiedByName = "mapCpf")
    @Mapping(target = "emailUsuario", source = "email", qualifiedByName = "mapEmail")
    @Mapping(target = "consultas", ignore = true)
    Medico medicoJpaParaDominio(MedicoJPA medico);

    @Named("mapEmail")
    default EmailUsuario mapEmail(String email){
        return new EmailUsuario(email);
    }

    @Named("mapCpf")
    default CPF  mapCpf(String cpf){
        return new CPF(cpf);
    }
}