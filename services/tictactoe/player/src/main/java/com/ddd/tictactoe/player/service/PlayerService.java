package com.ddd.tictactoe.player.service;

import org.springframework.stereotype.Service;

import com.ddd.tictactoe.player.model.Coordinate;
import com.ddd.tictactoe.player.model.Player;
import com.ddd.tictactoe.player.model.PlayerType;
import com.ddd.tictactoe.player.model.ai.NextMove;
import com.ddd.tictactoe.player.model.ai.NextMoveRequest;
import com.ddd.tictactoe.player.model.board.Board;
import com.ddd.tictactoe.player.proxy.BoardProxy;
import com.ddd.tictactoe.player.proxy.TicTacToeAIProxy;
import com.ddd.tictactoe.player.repository.Players;

@Service
public class PlayerService {
    private final Players players;
    private final TicTacToeAIProxy ticTacToeAIProxy;
    private final BoardProxy boardProxy;

    public PlayerService(Players players, TicTacToeAIProxy ticTacToeAIProxy, BoardProxy boardProxy) {
        this.players = players;
        this.ticTacToeAIProxy = ticTacToeAIProxy;
        this.boardProxy = boardProxy;
    }

    public Player createPlayer(String name, PlayerType playerType) {
        String id = java.util.UUID.randomUUID().toString();

        return players.addPlayer(new Player(id, name, playerType, new Coordinate(0, 0), false));
    }

    public Player getPlayer(String id) {
        return players.getPlayer(id);
    }

    public Iterable<Player> getAll() {
        return players.getAllPlayers();
    }

    public void setNextMove(String id, Coordinate coordinate) {
        Player player = players.getPlayer(id);
        player.setNextMove(coordinate);
        player.setNextMoveSet(true);

    }

    public Coordinate getNextMove(String id, String gameId, String mark) {
        Player player = players.getPlayer(id);
        if (player.getType() == PlayerType.COMPUTER) {
            Board board = boardProxy.getBoard(gameId);

            NextMove nextMove = ticTacToeAIProxy.nextMove(new NextMoveRequest(mark, board.board()));

            return new Coordinate(nextMove.row(), nextMove.column());
        }

        if (player.isNextMoveSet()) {
            player.setNextMoveSet(false);
            return player.getNextMove();
        } else {
            return null;
        }
    }

}
