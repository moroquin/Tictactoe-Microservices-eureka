package com.ddd.tictactoe.game.model;

import com.ddd.tictactoe.game.model.player.Player;

public record NewGame(String id, Player playerX, Player playerO) {
}
