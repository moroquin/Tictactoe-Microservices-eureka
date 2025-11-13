package com.ddd.tictactoe.turn.service;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ddd.tictactoe.turn.model.Coordinate;
import com.ddd.tictactoe.turn.model.Mark;
import com.ddd.tictactoe.turn.model.ResponseCodes;
import com.ddd.tictactoe.turn.model.Turn;
import com.ddd.tictactoe.turn.model.controller.NewTurnRequest;
import com.ddd.tictactoe.turn.model.proxy.MoveRequest;
import com.ddd.tictactoe.turn.model.proxy.MoveResponse;
import com.ddd.tictactoe.turn.model.proxy.NextMoveResponse;
import com.ddd.tictactoe.turn.proxy.BoardProxy;
import com.ddd.tictactoe.turn.proxy.PlayerProxy;
import com.ddd.tictactoe.turn.repository.Turns;

@Service
public class TurnService {
    private static final Logger log = LoggerFactory.getLogger(TurnService.class);
    
    private final Turns turns;
    private final PlayerProxy playerProxy;
    private final BoardProxy boardProxy;
    
    public TurnService(Turns turns, PlayerProxy playerProxy, BoardProxy boardProxy) {
        this.turns = turns;
        this.playerProxy = playerProxy;
        this.boardProxy = boardProxy;
    }

    public String newTurn(String gameId, NewTurnRequest newTurnRequest) {
        String id = java.util.UUID.randomUUID().toString();

        turns.save(new Turn(id, gameId, newTurnRequest.playerIdX(), newTurnRequest.playerIdO(), null));

        return id;
    }

    public ResponseCodes makeMove(String gameId, String playerId, Coordinate coordinate) {
        log.info("Making move for game: {}, player: {}, coordinate: {},{}", 
                gameId, playerId, coordinate.getRow(), coordinate.getCol());
        
        if (!turns.isTurnValid(gameId, playerId)){
            log.warn("Invalid turn for game: {}, player: {}", gameId, playerId);
            return ResponseCodes.NOT_YOUR_TURN;
        }
        
        NextMoveResponse nextMoveResponse = playerProxy.getNextMove(playerId);
        if (nextMoveResponse.responseCode() != ResponseCodes.OK) {
            log.warn("Failed to get next move for player: {}, response: {}", 
                    playerId, nextMoveResponse.responseCode());
            return nextMoveResponse.responseCode();
        }

        Mark mark = turns.getPlayerMark(playerId, gameId);
        log.info("Player {} has mark: {}", playerId, mark);
        
        MoveResponse response = boardProxy.move(gameId, new MoveRequest(
                nextMoveResponse.row(), nextMoveResponse.column(), mark));
        
        ResponseCodes responseCode = ResponseCodes.valueOf(response.responseCode());
        log.info("Board move response: {}", responseCode);
        
        return responseCode;
    }

    public Iterable<Turn> getAllTurns() {
        return turns.getAll();
        
    }
}
