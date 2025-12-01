package com.ddd.tictactoe.game.model.board;

import com.ddd.tictactoe.game.model.Mark;

public record Board(String id, String idGame, String idPlayerX, String idPlayerO, Mark[][] board) {
}