package com.ddd.tictactoe.game.model.turn;

import com.ddd.tictactoe.game.model.ResponseCodes;

public record TurnMoveResponse(ResponseCodes responseCode, String message) {
    
}
