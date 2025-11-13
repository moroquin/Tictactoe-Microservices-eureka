package com.ddd.tictactoe.player.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddd.tictactoe.player.model.Coordinate;
import com.ddd.tictactoe.player.model.SetCoordinateRequest;
import com.ddd.tictactoe.player.model.NextMoveResponse;
import com.ddd.tictactoe.player.model.Player;
import com.ddd.tictactoe.player.model.PlayerRequest;
import com.ddd.tictactoe.player.model.PlayerType;
import com.ddd.tictactoe.player.model.Response;
import com.ddd.tictactoe.player.model.ResponseCodes;
import com.ddd.tictactoe.player.service.PlayerService;

@RestController
@RequestMapping("/player")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @PostMapping("/create")
    public Player createPlayer(@RequestBody PlayerRequest request) {
        Player player = playerService.createPlayer(request.name(), PlayerType.valueOf(request.playerType()));
        return player;
    }

    @GetMapping("/get/{id}")
    public Player getPlayer(@PathVariable("id") String id) {
        return playerService.getPlayer(id);
    }

    @GetMapping("/all")
    public Iterable<Player> getPlayerTypes() {
        return playerService.getAll();
    }

    @PostMapping("/set/next/move/{playerId}")
    public Response setNextMove(@PathVariable("playerId") String playerId, @RequestBody SetCoordinateRequest nextMove) {
        playerService.setNextMove(playerId, new Coordinate(nextMove.row(), nextMove.column()));
        return new Response(ResponseCodes.OK);
    }

    @GetMapping("/get/next/move/{playerId}")
    public NextMoveResponse getNextMove(@PathVariable("playerId") String playerId) {
        Coordinate coordinate = playerService.getNextMove(playerId);
        if (coordinate == null){
            return new NextMoveResponse(0,0, ResponseCodes.NO_MOVE_SET);
        }

        return new NextMoveResponse(coordinate.getRow(), coordinate.getCol(), ResponseCodes.OK);
    }

    
}
