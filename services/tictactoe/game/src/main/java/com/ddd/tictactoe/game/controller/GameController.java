package com.ddd.tictactoe.game.controller;

import com.ddd.tictactoe.game.model.*;
import com.ddd.tictactoe.game.model.board.Board;
import com.ddd.tictactoe.game.model.board.ResponseBoardStatus;
import com.ddd.tictactoe.game.model.player.Response;
import com.ddd.tictactoe.game.model.player.SetCoordinateRequest;
import com.ddd.tictactoe.game.model.turn.TurnMoveRequest;
import com.ddd.tictactoe.game.model.turn.TurnMoveResponse;
import com.ddd.tictactoe.game.service.GameService;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/game")
public class GameController {

    private static final Logger log = LoggerFactory.getLogger(GameController.class);

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/new")
    public NewGame newGame(@RequestBody NewGameRequest request) {

        return gameService.newGame(request);
    }

    @GetMapping("/status/{idGame}")
    public ResponseBoardStatus getGameStatus(@PathVariable String idGame) {
        return gameService.getGameStatus(idGame);
    }

    @GetMapping("/all")
    public List<Game> getAllGames() {
        return gameService.getAllGames();
    }

    @GetMapping("/board/{idGame}")
    public Board getBoard(@PathVariable String idGame) {
        return gameService.getBoard(idGame);
    }

    @PostMapping("/move/{idGame}")
    public TurnMoveResponse move(@PathVariable("idGame") String idGame, @RequestBody TurnMoveRequest request) {

        return gameService.makeMove(idGame, request);
    }

    @PostMapping("/set/next/move/{playerId}")
    public Response setNextMove(@PathVariable("playerId") String playerId, @RequestBody SetCoordinateRequest nextMove) {
        Response response = gameService.setNextMove(playerId, nextMove);
        return response;
    }

}
