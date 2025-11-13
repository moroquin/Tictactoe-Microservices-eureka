package com.ddd.tictactoe.turn.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.ddd.tictactoe.turn.model.Mark;
import com.ddd.tictactoe.turn.model.Turn;

@Repository
public class Turns {
    private final Map<String, Turn> turns = new HashMap<>();

    public Turn get(String id) {
        return turns.get(id);
    }

    public void save(Turn turn) {
        turns.put(turn.getGameId(), turn);
    }

    public boolean isTurnValid(String gameId, String playerId) {
        Turn turn = turns.get(gameId);

        if (turn.getLastMarkMove() == null) {
            return true;
        }
        if (turn.getLastMarkMove() == Mark.X) {
            return (turn.getPlayerIdO() == playerId);
        } else {
            return (turn.getPlayerIdX() == playerId);
        }
    }

    public void applyTurn(String gameId, Mark mark) {
        Turn turn = turns.get(gameId);
        if (turn.getLastMarkMove() == null) {
            turn.setLastMarkMove(mark);
            return;
        }
        if (turn.getLastMarkMove() == Mark.X) {
            turn.setLastMarkMove(Mark.O);
        } else {
            turn.setLastMarkMove(Mark.X);
        }
    }

    public Mark getPlayerMark(String idPlayer, String gameId) {
        Turn turn = turns.get(gameId);
        System.out.println(turn.toString());
        if (turn.getPlayerIdO().equals(idPlayer)) {
            return Mark.O;
        }
        if (turn.getPlayerIdX().equals(idPlayer)) {
            return Mark.X;
        }   
        return null;
    }

    public Iterable<Turn> getAll() {
        return turns.values();
    }
}
