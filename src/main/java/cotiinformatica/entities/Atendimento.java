package cotiinformatica.entities;


import java.time.LocalDateTime;
import java.util.UUID;

public class Atendimento {
    private UUID id;
    private LocalDateTime dataHora;
    private String pergunta;
    private String resposta;

    public Atendimento(){
        id = UUID.randomUUID();
        dataHora = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }


    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getPergunta() {
        return pergunta;
    }

    public void setPergunta(String pergunta) {
        this.pergunta = pergunta;
    }

    public String getResposta() {
        return resposta;
    }

    public void setResposta(String resposta) {
        this.resposta = resposta;
    }
}
