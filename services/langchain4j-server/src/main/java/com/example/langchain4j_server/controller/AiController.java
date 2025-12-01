package com.example.langchain4j_server.controller;

import com.example.langchain4j_server.service.AssistantService;
import com.example.langchain4j_server.model.NextMove;
import com.example.langchain4j_server.model.NextMoveRequest;
import com.example.langchain4j_server.service.TicTacToeAIService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AssistantService service;
    private final TicTacToeAIService ticTacToeAIService;

    public AiController(AssistantService service, TicTacToeAIService ticTacToeAIService) {
        this.service = service;
        this.ticTacToeAIService = ticTacToeAIService;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody Map<String, String> body) {
        return service.answer(body.get("question"));
    }

    @PostMapping("/next-move")
    public NextMove nextMove(@RequestBody NextMoveRequest body) {
        System.out.println("\n\n\nNext move request: " + body);
        return ticTacToeAIService.getNextMove(body.board(), body.player());
    }

    @PostMapping("/next-dumb-move")
    public NextMove nextDumbMove(@RequestBody NextMoveRequest body) {
        System.out.println("\n\n\nNext move request: " + body);
        return ticTacToeAIService.getNextDumbMove(body.board(), body.player());
    }

}
