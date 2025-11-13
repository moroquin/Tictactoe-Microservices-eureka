package com.ddd.tictactoe.game.model.turn;

public record TurnMoveRequest(String playerId, int row, int column) {
    
}
