package br.com.clinicaMedica.demo.application.atendente;

import br.com.clinicaMedica.demo.domain.atendente.Atendente;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/atendente")
public class AtendenteController {

    private final AtendenteService atendenteService;
    private final AtendenteMapper atendenteMapper;

    public AtendenteController(AtendenteService atendenteService, AtendenteMapper atendenteMapper) {
        this.atendenteService = atendenteService;
        this.atendenteMapper = atendenteMapper;
    }

    @GetMapping
    public ResponseEntity<List<Atendente>> listarAtendentes() {
        return ResponseEntity.ok().body(atendenteService.listarAtendentes());
    }

    @PostMapping
    public ResponseEntity<Atendente> cadastrarAtendente(@RequestBody @Valid CriarAtendenteDTO criarAtendenteDTO) {
        Atendente atendente = atendenteService.criarAtendente(atendenteMapper.dtoParaDominio(criarAtendenteDTO));
        return ResponseEntity.ok().body(atendente);
    }
}
