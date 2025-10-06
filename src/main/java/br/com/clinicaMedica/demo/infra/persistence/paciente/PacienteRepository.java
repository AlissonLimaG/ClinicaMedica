package br.com.clinicaMedica.demo.infra.persistence.paciente;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PacienteRepository extends JpaRepository<PacienteJPA, UUID> {
}
