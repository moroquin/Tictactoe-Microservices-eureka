package com.ddd.tictactoe.game.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ddd.tictactoe.game.model.turn.NewTurnRequest;
import com.ddd.tictactoe.game.model.turn.NewTurnResponse;
import com.ddd.tictactoe.game.model.turn.TurnMoveRequest;
import com.ddd.tictactoe.game.model.turn.TurnMoveResponse;

@FeignClient(name = "turn", url = "${turn.service.url}")
public interface TurnProxy {

    @GetMapping("/turn/new")
    NewTurnResponse nextTurn(@RequestBody NewTurnRequest request);

    @PostMapping("/turn/move/{idGame}")
    TurnMoveResponse makeMove(@PathVariable("idGame") String idGame, @RequestBody TurnMoveRequest request);
    
}
