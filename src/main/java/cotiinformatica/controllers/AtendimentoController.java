package cotiinformatica.controllers;

import cotiinformatica.entities.Atendimento;
import cotiinformatica.repositories.AtendimentoRepository;
import cotiinformatica.services.OpenAiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/atendimentos")
@CrossOrigin(origins = "*")
public class AtendimentoController {

    private final OpenAiService openAiService;
    private final AtendimentoRepository atendimentoRepository;

    public AtendimentoController(
            OpenAiService openAiService,
            AtendimentoRepository atendimentoRepository) {

        this.openAiService = openAiService;
        this.atendimentoRepository = atendimentoRepository;
    }

    @PostMapping
    public ResponseEntity<Atendimento> realizarAtendimento(
            @RequestBody Atendimento atendimento) {

        var resposta = openAiService.enviarPergunta(
                atendimento.getPergunta()
        );

        atendimento.setResposta(resposta);

        atendimentoRepository.salvar(atendimento);

        return ResponseEntity.ok(atendimento);
    }
}