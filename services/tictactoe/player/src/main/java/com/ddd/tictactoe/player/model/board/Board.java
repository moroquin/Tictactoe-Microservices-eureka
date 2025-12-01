package com.ddd.tictactoe.player.model.board;

import com.ddd.tictactoe.player.model.ai.Mark;

public record Board(String id, String idGame, String idPlayerX, String idPlayerO, Mark[][] board) {
}