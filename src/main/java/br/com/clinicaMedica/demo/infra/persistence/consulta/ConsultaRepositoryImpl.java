package br.com.clinicaMedica.demo.infra.persistence.consulta;

import br.com.clinicaMedica.demo.domain.consulta.ConsultaRepository;

public class ConsultaRepositoryImpl implements ConsultaRepository {

    private final ConsultaJpaRepository repository;

    public ConsultaRepositoryImpl(ConsultaJpaRepository repository) {
        this.repository = repository;
    }


}
