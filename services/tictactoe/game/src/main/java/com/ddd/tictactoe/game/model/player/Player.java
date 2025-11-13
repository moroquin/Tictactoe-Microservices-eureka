package com.ddd.tictactoe.game.model.player;

import com.ddd.tictactoe.game.model.Coordinate;

public record Player(String id, String name, PlayerType type, Coordinate nextMove, boolean isNextMoveSet) {

}