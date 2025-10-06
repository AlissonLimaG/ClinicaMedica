package br.com.clinicaMedica.demo.application.atendente;

import br.com.clinicaMedica.demo.domain.atendente.Atendente;
import br.com.clinicaMedica.demo.infra.persistence.atendente.AtendenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtendenteService {

    private final AtendenteRepository atendenteRepository;
    private final AtendenteMapper atendenteMapper;

    public AtendenteService(AtendenteRepository atendenteRepository, AtendenteMapper atendenteMapper) {
        this.atendenteRepository = atendenteRepository;
        this.atendenteMapper = atendenteMapper;
    }

    public Atendente criarAtendente(Atendente atendente){
        var novoAtendente = atendenteMapper.dominioParaEntidadeJPA(atendente);
        var atendentee = atendenteRepository.save(novoAtendente);
        return atendente;
    }

    public List<Atendente> listarAtendentes(){
        return atendenteRepository.findAll()
                .stream()
                .map(atendenteMapper::entidadeJpaParaDominio)
                .toList();
    }
}
