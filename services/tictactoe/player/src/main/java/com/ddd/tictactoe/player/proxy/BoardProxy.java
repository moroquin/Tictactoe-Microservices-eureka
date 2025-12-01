package com.ddd.tictactoe.player.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ddd.tictactoe.player.model.board.Board;

@FeignClient(name = "TICTACTOE-BOARD-SERVICE")
public interface BoardProxy {

    @GetMapping("/board/{idGame}")
    public Board getBoard(@PathVariable String idGame);

}
