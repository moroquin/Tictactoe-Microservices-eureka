package com.example.langchain4j_server.assistant;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface Assistant {
    
    @SystemMessage("Eres un asistente experto en microservicios y Java.")
    @UserMessage("{{text}}")
    String answer(String text);
}
