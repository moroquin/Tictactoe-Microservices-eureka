package com.ddd.tictactoe.turn.model.controller;

public record TurnMoveRequest(String playerId, int row, int column) {
    
}
