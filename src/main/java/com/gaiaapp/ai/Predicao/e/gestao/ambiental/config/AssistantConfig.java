package com.gaiaapp.ai.Predicao.e.gestao.ambiental.config;


import com.gaiaapp.ai.Predicao.e.gestao.ambiental.service.AssistentAiService;
import com.gaiaapp.ai.Predicao.e.gestao.ambiental.utils.AssistantTools;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AssistantConfig {

    @Value("${gemini-api-key}")
    private String geminiKey;

    @Value("${gemini-model}")
    private String geminiModel;


    @Bean
    public GoogleAiGeminiChatModel googleAiGeminiChatModel() {
        return GoogleAiGeminiChatModel.builder()
                .apiKey(geminiKey)
                .modelName(geminiModel)
                .build();
    }

    @Bean
    public AssistentAiService assistant(GoogleAiGeminiChatModel model, AssistantTools assistantTools) {
        return AiServices.builder(AssistentAiService.class)
                .chatModel(model)
                .tools(assistantTools) // aqui é registrado o ferramental no agente de IA.
                .build();
    }

}
