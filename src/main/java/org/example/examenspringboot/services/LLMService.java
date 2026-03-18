package org.example.examenspringboot.services;

import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.stereotype.Service;

@Service
public class LLMService {
    private final OllamaChatModel chatModel;

    public LLMService(OllamaChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String generateRecomendacionEstadisticas(String seed){
        var response = chatModel.call(
                new Prompt(
                        " Quiero que en base a las estadisticas de esta tienda "+seed+
                                " me hagas una recomendacion para mejorarlas que no sea superior a 30 palabras."
                        ,
                        OllamaChatOptions.builder()
                                .model("llama3")
                                .temperature(1.0)
                                .build()
                ));
        return  response.getResult().getOutput().getText();
    }
}
