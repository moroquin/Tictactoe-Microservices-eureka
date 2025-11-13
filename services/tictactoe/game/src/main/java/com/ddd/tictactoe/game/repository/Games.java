package com.ddd.tictactoe.game.repository;

import org.springframework.stereotype.Repository;

import com.ddd.tictactoe.game.model.Game;

import java.util.ArrayList;
import java.util.List;

@Repository
public class Games {
    private List<Game> games;

    public Games() {
        this.games = new ArrayList<>();
    }

    public Game addGame(Game game) {
        this.games.add(game);
        return game;
    }

    public List<Game> getGames() {
        return games;
    }
}
