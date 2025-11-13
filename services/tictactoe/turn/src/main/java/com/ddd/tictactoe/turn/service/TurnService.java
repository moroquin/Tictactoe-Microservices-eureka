package com.ddd.tictactoe.turn.service;

import org.springframework.stereotype.Service;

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
        if (!turns.isTurnValid(gameId, playerId)){
            return ResponseCodes.NOT_YOUR_TURN;
        }
        NextMoveResponse nextMoveResponse = playerProxy.getNextMove(playerId);
        if (nextMoveResponse.responseCode() != ResponseCodes.OK) {
            return nextMoveResponse.responseCode();
        }

        Mark mark = turns.getPlayerMark(playerId, gameId);
        System.out.println("\n\n\n/n/n/n/n");
        System.out.println(mark.toString());
        MoveResponse response = boardProxy.move(gameId, new MoveRequest(nextMoveResponse.row(), nextMoveResponse.column(), mark ));
        ResponseCodes responseCode = ResponseCodes.valueOf(response.responseCode());
        if (responseCode != ResponseCodes.OK) {
            return responseCode;
        }

        return ResponseCodes.OK;
    }

    public Iterable<Turn> getAllTurns() {
        return turns.getAll();
        
    }
}
