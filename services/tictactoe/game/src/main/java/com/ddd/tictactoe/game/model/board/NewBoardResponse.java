package com.ddd.tictactoe.game.model.board;

import com.ddd.tictactoe.game.model.ResponseCodes;

public record NewBoardResponse(ResponseCodes responseCode, String message, String idBoard) {
    
}
