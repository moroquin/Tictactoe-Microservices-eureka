package com.ddd.tictactoe.turn.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddd.tictactoe.turn.model.Coordinate;
import com.ddd.tictactoe.turn.model.ResponseCodes;
import com.ddd.tictactoe.turn.model.Turn;
import com.ddd.tictactoe.turn.model.controller.GameOverResponse;
import com.ddd.tictactoe.turn.model.controller.GetTurnResponse;
import com.ddd.tictactoe.turn.model.controller.NewTurnRequest;
import com.ddd.tictactoe.turn.model.controller.NewTurnResponse;
import com.ddd.tictactoe.turn.model.controller.TurnMoveRequest;
import com.ddd.tictactoe.turn.model.controller.TurnMoveResponse;
import com.ddd.tictactoe.turn.model.controller.WinnerResponse;
import com.ddd.tictactoe.turn.service.TurnService;

@RestController
@RequestMapping("/turn")
public class TurnController {

    private static final Logger log = LoggerFactory.getLogger(TurnController.class);

    private final TurnService turnService;
    

    public TurnController(TurnService turnService ) {
        this.turnService = turnService;
      
    }

    @PostMapping("/new")
    public NewTurnResponse newTurn(@RequestBody NewTurnRequest request) {

        String id = turnService.newTurn(request.gameId(), request);

        return new NewTurnResponse(ResponseCodes.OK, id);
    }
    
    @GetMapping("/get/{idGame}")
    public GetTurnResponse getTurn(@PathVariable("idGame") String idGame) {
        return new GetTurnResponse();
    }

    @PostMapping("/move/{idGame}")
    public TurnMoveResponse move(@PathVariable("idGame") String idGame, @RequestBody TurnMoveRequest request) {
        ResponseCodes response = turnService.makeMove(idGame, request.playerId(), new Coordinate(request.row(), request.column()) );
        if (response != ResponseCodes.OK) {
            return new TurnMoveResponse(response, "ERROR");
        }
        return new TurnMoveResponse(response, "OK");
    }

    @GetMapping("/winner/{idGame}")
    public WinnerResponse winner(@PathVariable("idGame") String idGame) {
        return new WinnerResponse();
    }

    @GetMapping("/game/over/{idGame}")
    public GameOverResponse gameOver(@PathVariable("idGame") String idGame) {
        return new GameOverResponse();
    }

    @GetMapping("/all")
    public Iterable<Turn> getAll(){
        return turnService.getAllTurns();
    }


}
