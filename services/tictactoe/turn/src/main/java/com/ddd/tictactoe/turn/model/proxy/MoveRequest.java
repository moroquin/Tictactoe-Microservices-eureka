package com.ddd.tictactoe.turn.model.proxy;

import com.ddd.tictactoe.turn.model.Mark;

public record MoveRequest(int row, int col, Mark mark) {
    
}
