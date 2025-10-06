package br.com.clinicaMedica.demo.application.atendente;

import br.com.clinicaMedica.demo.domain.atendente.Atendente;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.CPF;
import br.com.clinicaMedica.demo.domain.commons.valuesObjects.EmailUsuario;
import br.com.clinicaMedica.demo.infra.persistence.atendente.AtendenteJPA;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface AtendenteMapper {

    @Mapping(target = "cpf", source = "cpf", qualifiedByName = "toCPF")
    @Mapping(target = "email", source = "email", qualifiedByName = "toEmail")
    Atendente dtoParaDominio(CriarAtendenteDTO dto);

    @Mapping(target = "cpf", source = "cpf.numero")
    @Mapping(target = "email", source = "email.email")
    AtendenteJPA dominioParaEntidadeJPA(Atendente atendente);

    @Mapping(target = "cpf", source = "cpf", qualifiedByName = "toCPF")
    @Mapping(target = "email", source = "email", qualifiedByName = "toEmail")
    Atendente entidadeJpaParaDominio(AtendenteJPA dto);

    @Named("toCPF")
    static CPF toCPF(String cpf) {
        return new CPF(cpf);
    }

    @Named("getCPF")
    static String getCPF(CPF cpf) {
        return cpf.getNumero();
    }

    @Named("toEmail")
    static EmailUsuario toEmail(String email) {
        return new EmailUsuario(email);
    }

}
