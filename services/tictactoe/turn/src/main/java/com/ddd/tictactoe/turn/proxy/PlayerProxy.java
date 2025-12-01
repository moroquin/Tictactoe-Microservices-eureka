package com.ddd.tictactoe.turn.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ddd.tictactoe.turn.model.proxy.NextMoveResponse;

@FeignClient(name = "TICTACTOE-PLAYER-SERVICE")
public interface PlayerProxy {

    @GetMapping("/player/get/next/move/{playerId}/{gameId}/{mark}")
    NextMoveResponse getNextMove(@PathVariable("playerId") String playerId, @PathVariable("gameId") String gameId,
            @PathVariable("mark") String mark);

}
