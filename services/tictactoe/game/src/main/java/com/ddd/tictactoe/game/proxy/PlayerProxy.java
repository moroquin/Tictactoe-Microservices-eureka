package com.ddd.tictactoe.game.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ddd.tictactoe.game.model.player.Player;
import com.ddd.tictactoe.game.model.player.PlayerRequest;
import com.ddd.tictactoe.game.model.player.Response;
import com.ddd.tictactoe.game.model.player.SetCoordinateRequest;

@FeignClient(name = "player", url = "${player.service.url}")
public interface PlayerProxy {

    @PostMapping("/player/create")
    public Player createPlayer(@RequestBody PlayerRequest request);

    @PostMapping("player/set/next/move/{playerId}")
    Response setNextMove(@PathVariable("playerId") String playerId, @RequestBody SetCoordinateRequest nextMove);
    
}
