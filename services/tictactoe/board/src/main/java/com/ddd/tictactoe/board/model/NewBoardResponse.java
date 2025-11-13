package com.ddd.tictactoe.board.model;

public record NewBoardResponse(ResponseCodes responseCode, String message, String idBoard) {
    
}
