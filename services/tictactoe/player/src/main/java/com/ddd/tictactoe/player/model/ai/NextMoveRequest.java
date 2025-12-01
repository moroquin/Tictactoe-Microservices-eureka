package com.ddd.tictactoe.player.model.ai;

public record NextMoveRequest(String player, Mark[][] board) {
}
