package com.ddd.tictactoe.game.model.turn;

import com.ddd.tictactoe.game.model.ResponseCodes;

public record NewTurnResponse(ResponseCodes responseCodes, String idTurn, String idBoard) {
    
}
