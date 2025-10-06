package br.com.clinicaMedica.demo.infra.persistence.medico;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MedicoRepository extends JpaRepository<MedicoJPA, UUID> {
}
