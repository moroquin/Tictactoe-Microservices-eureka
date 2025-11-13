package com.ddd.tictactoe.player.service;

import org.springframework.stereotype.Service;

import com.ddd.tictactoe.player.model.Coordinate;
import com.ddd.tictactoe.player.model.Player;
import com.ddd.tictactoe.player.model.PlayerType;
import com.ddd.tictactoe.player.repository.Players;

@Service
public class PlayerService {
    private final Players players;

    public PlayerService(Players players) {
        this.players = players;
    }

    public Player createPlayer(String name, PlayerType playerType) {
        String id = java.util.UUID.randomUUID().toString();

        return players.addPlayer(new Player(id,name,playerType,new Coordinate(0,0), false));
    }

    public Player getPlayer(String id) {
        return players.getPlayer(id);
    }

    public Iterable<Player> getAll(){
        return players.getAllPlayers();
    }

    public void setNextMove(String id, Coordinate coordinate) {
        Player player = players.getPlayer(id); 
        player.setNextMove(coordinate);
        player.setNextMoveSet(true);

    }

    public Coordinate getNextMove(String id) {
        Player player = players.getPlayer(id); 
        if (player.isNextMoveSet()) {
            player.setNextMoveSet(false);
            return player.getNextMove();
        } else {
            return null;
        }
    }
    
}
