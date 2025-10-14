package br.com.clinicaMedica.demo.application.consulta;

import br.com.clinicaMedica.demo.domain.consulta.Consulta;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/consulta")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @GetMapping
    public ResponseEntity<List<ListarConsultasDTO>> listarConsultas() {
        var consultas = consultaService.listarConsultas();
        return ResponseEntity.ok().body(consultas);
    }

    @PostMapping
    public ResponseEntity<Consulta> agendarConsulta(@RequestBody @Valid CriarConsultaDTO criarConsultaDTO) {
        var consultaCriada = consultaService
                .agendarConsulta(
                        criarConsultaDTO.dataHora(),
                        criarConsultaDTO.pacienteId(),
                        criarConsultaDTO.medicoId());

        return ResponseEntity.ok(consultaCriada);
    }
}
