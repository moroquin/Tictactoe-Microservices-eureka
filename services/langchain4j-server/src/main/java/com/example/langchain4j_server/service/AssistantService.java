package com.example.langchain4j_server.service;

import com.example.langchain4j_server.assistant.Assistant;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {

    private final Assistant assistant;

    public AssistantService(Assistant assistant) {
        this.assistant = assistant;
    }

    public String answer(String question) {
        return assistant.answer(question);
    }
}

