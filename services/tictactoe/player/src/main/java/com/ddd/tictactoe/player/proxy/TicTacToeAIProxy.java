package com.ddd.tictactoe.player.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ddd.tictactoe.player.model.ai.NextMove;
import com.ddd.tictactoe.player.model.ai.NextMoveRequest;

@FeignClient(name = "TICTACTOE-AI-SERVICE")
public interface TicTacToeAIProxy {

    @PostMapping("/api/ai/next-move")
    public NextMove nextMove(@RequestBody NextMoveRequest body);

}
