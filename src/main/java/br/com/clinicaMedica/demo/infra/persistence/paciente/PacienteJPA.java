package br.com.clinicaMedica.demo.infra.persistence.paciente;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.Endereco;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity(name = "TB_PACIENTE")
public class PacienteJPA {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String cpf;

    private String nome;

    private String email;

    @Embedded
    private Endereco endereco;

    @OneToMany(mappedBy = "paciente")
    private List<ConsultaJPA> consultas;
}
