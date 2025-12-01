package com.example.langchain4j_server.config;

import com.example.langchain4j_server.assistant.Assistant;
import com.example.langchain4j_server.assistant.TicTacToeAssistant;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AssistantConfig {

    @Bean
    public Assistant assistant(OpenAiChatModel model) {
        return AiServices.create(Assistant.class, model);
    }

    @Bean
    public TicTacToeAssistant ticTacToeAssistant(OpenAiChatModel model) {
        return AiServices.create(TicTacToeAssistant.class, model);
    }

}
