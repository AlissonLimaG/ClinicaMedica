package br.com.clinicaMedica.demo.infra.persistence.atendente;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AtendenteRepository extends JpaRepository<AtendenteJPA, UUID> {
}
