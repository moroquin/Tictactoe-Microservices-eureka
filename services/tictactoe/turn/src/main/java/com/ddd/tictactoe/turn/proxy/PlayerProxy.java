package com.ddd.tictactoe.turn.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ddd.tictactoe.turn.model.proxy.NextMoveResponse;

@FeignClient(name = "player", url = "${player.service.url}")
public interface PlayerProxy {
    
    @GetMapping("/player/get/next/move/{playerId}")
    NextMoveResponse getNextMove(@PathVariable("playerId") String playerId);
    
}
