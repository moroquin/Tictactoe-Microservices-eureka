package com.ddd.tictactoe.player.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.ddd.tictactoe.player.model.Player;

@Repository
public class Players {
    private final Map<String, Player> players = new HashMap<>();

    public Player addPlayer(Player player) {
        players.put(player.getId(), player);
        return player;
    }

    public Player getPlayer(String id) {
        return players.get(id);
    }

    public Iterable<Player>  getAllPlayers() {
        return players.values();
    }
    
}
