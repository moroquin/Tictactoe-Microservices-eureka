package com.ddd.tictactoe.player.model;

public record NextMoveResponse(int row, int column, ResponseCodes responseCode) {
    
}
