
package com.ddd.tictactoe.player.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger log = LoggerFactory.getLogger(PlayerController.class);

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
    public Response setNextMove(@PathVariable("playerId") String playerId,
            @RequestBody SetCoordinateRequest nextMove) {
        log.info("Setting next move for player: {} to position: {},{}",
                playerId, nextMove.row(), nextMove.column());

        playerService.setNextMove(playerId, new Coordinate(nextMove.row(), nextMove.column()));
        return new Response(ResponseCodes.OK);
    }

    @GetMapping("/get/next/move/{playerId}/{gameId}/{mark}")
    public NextMoveResponse getNextMove(@PathVariable("playerId") String playerId,
            @PathVariable("gameId") String gameId, @PathVariable("mark") String mark) {
        log.info("Getting next move for player: {}", playerId);

        Coordinate coordinate = playerService.getNextMove(playerId, gameId, mark);
        if (coordinate == null) {
            log.warn("No move set for player: {}", playerId);
            return new NextMoveResponse(0, 0, ResponseCodes.NO_MOVE_SET);
        }

        log.info("Returning move for player: {} - position: {},{}",
                playerId, coordinate.getRow(), coordinate.getCol());
        return new NextMoveResponse(coordinate.getRow(), coordinate.getCol(), ResponseCodes.OK);
    }

}
