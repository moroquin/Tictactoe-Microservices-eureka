package com.ddd.tictactoe.turn.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ddd.tictactoe.turn.model.proxy.IsFullResponse;
import com.ddd.tictactoe.turn.model.proxy.MoveRequest;

@FeignClient(name = "board", url = "${board.service.url}")
public interface BoardProxy {

    
    @PostMapping("/board/move/{gameId}")
    com.ddd.tictactoe.turn.model.proxy.MoveResponse move(@PathVariable("gameId") String gameId, @RequestBody MoveRequest moveRequest);

    @GetMapping("/board/full/{gameId}")
    IsFullResponse getBoard(@PathVariable("gameId") String gameId);

}
