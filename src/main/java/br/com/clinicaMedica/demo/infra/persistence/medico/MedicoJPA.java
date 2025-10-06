package br.com.clinicaMedica.demo.infra.persistence.medico;

import br.com.clinicaMedica.demo.domain.commons.valuesObjects.Endereco;
import br.com.clinicaMedica.demo.domain.medico.Especialidade;
import br.com.clinicaMedica.demo.infra.persistence.consulta.ConsultaJPA;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity(name = "TB_MEDICO")
public class MedicoJPA {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String crm;

    private String cpf;

    private String nome;

    private String email;

    private Especialidade especialidade;

    @Embedded
    private Endereco endereco;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private List<ConsultaJPA> consultas = new ArrayList<ConsultaJPA>();

    private boolean ativo;
}
