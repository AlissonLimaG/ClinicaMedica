package br.com.clinicaMedica.demo.application.paciente;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario;
import br.com.clinicaMedica.demo.domain.paciente.Paciente;
import br.com.clinicaMedica.demo.infra.persistence.paciente.PacienteJPA;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface PacienteMapper {


    @Mapping(target = "cpf", source = "cpf.numero")
    @Mapping(target = "email", source = "emailUsuario.email")
    @Mapping(target = "consultas", ignore = true)
    @Mapping(target = "id", ignore = true)
    PacienteJPA dominioParaPacienteJpa(Paciente paciente);

    @Mapping(target = "cpf", source = "cpf", qualifiedByName = "mapCpf")
    @Mapping(target = "emailUsuario", source = "email", qualifiedByName = "mapEmail")
    @Mapping(target = "consultas", ignore = true)
    Paciente pacienteJpaParaDominio(PacienteJPA paciente);

    @Named("mapEmail")
    default EmailUsuario mapEmail(String email){
        return new EmailUsuario(email);
    }

    @Named("mapCpf")
    default CPF mapCpf(String cpf){
        return new CPF(cpf);
    }
}
