package com.ddd.tictactoe.turn.model.controller;

import com.ddd.tictactoe.turn.model.ResponseCodes;

public record NewTurnResponse(ResponseCodes responseCodes, String idTurn) {
    
}
