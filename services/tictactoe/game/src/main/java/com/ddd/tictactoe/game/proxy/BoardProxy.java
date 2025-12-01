package com.ddd.tictactoe.game.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ddd.tictactoe.game.model.board.Board;
import com.ddd.tictactoe.game.model.board.NewBoardRequest;
import com.ddd.tictactoe.game.model.board.NewBoardResponse;
import com.ddd.tictactoe.game.model.board.ResponseBoardStatus;

@FeignClient(name = "TICTACTOE-BOARD-SERVICE")
public interface BoardProxy {

    @PostMapping("/board/new")
    NewBoardResponse createBoard(@RequestBody NewBoardRequest request);

    @GetMapping("/board/status/{idGame}")
    ResponseBoardStatus getBoardStatus(@PathVariable String idGame);

    @GetMapping("/board/{idGame}")
    Board getBoard(@PathVariable String idGame);
}
