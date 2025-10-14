package br.com.clinicaMedica.demo.infra.persistence.consulta;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConsultaJpaRepository extends JpaRepository<ConsultaJPA, UUID> {
    List<ConsultaJPA> findByPacienteId(UUID id);
    List<ConsultaJPA> findByMedicoId(UUID id);
}
