package com.ddd.tictactoe.game.model;

public record Game(String id, String playerX, String playerO, GameStatus status, String boardId, String turnId) {
}
