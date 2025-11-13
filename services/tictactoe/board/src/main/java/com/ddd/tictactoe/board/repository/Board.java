package com.ddd.tictactoe.board.repository;

import com.ddd.tictactoe.board.model.Mark;

public record Board(String id, String idGame, String idPlayerX, String idPlayerO, Mark[][] board){}