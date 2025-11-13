package com.ddd.tictactoe.turn.model.proxy;

import com.ddd.tictactoe.turn.model.ResponseCodes;

public record NextMoveResponse(int row, int column, ResponseCodes responseCode) {
    
}
