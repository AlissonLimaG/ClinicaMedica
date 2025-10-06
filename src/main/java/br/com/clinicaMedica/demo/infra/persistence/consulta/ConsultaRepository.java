package br.com.clinicaMedica.demo.infra.persistence.consulta;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConsultaRepository extends JpaRepository<ConsultaJPA, UUID> {
}
