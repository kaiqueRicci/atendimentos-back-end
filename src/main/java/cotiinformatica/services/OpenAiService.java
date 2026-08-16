package cotiinformatica.services;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.ResponseCreateParams;
import org.springframework.stereotype.Service;

@Service
public class OpenAiService {

    private final OpenAIClient client = OpenAIOkHttpClient.builder()
            .fromEnv()
            .build();

    public String enviarPergunta(String pergunta) {

        var params = ResponseCreateParams.builder()
                .model("gpt-4o-mini")
                .input(pergunta)
                .build();

        var response = client.responses().create(params);

        return response.output().stream()
                .flatMap(item -> item.message().stream())
                .flatMap(message -> message.content().stream())
                .flatMap(content -> content.outputText().stream())
                .map(outputText -> outputText.text())
                .collect(java.util.stream.Collectors.joining());
    }
}