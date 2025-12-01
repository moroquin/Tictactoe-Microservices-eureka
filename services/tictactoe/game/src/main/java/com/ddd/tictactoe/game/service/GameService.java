package com.ddd.tictactoe.game.service;

import com.ddd.tictactoe.game.model.Game;
import com.ddd.tictactoe.game.model.GameStatus;
import com.ddd.tictactoe.game.model.NewGame;
import com.ddd.tictactoe.game.model.NewGameRequest;
import com.ddd.tictactoe.game.model.PlayerType;
import com.ddd.tictactoe.game.model.board.Board;
import com.ddd.tictactoe.game.model.board.NewBoardRequest;
import com.ddd.tictactoe.game.model.board.NewBoardResponse;
import com.ddd.tictactoe.game.model.board.ResponseBoardStatus;
import com.ddd.tictactoe.game.model.player.Player;
import com.ddd.tictactoe.game.model.player.PlayerRequest;
import com.ddd.tictactoe.game.model.player.Response;
import com.ddd.tictactoe.game.model.player.SetCoordinateRequest;
import com.ddd.tictactoe.game.model.turn.NewTurnRequest;
import com.ddd.tictactoe.game.model.turn.NewTurnResponse;
import com.ddd.tictactoe.game.model.turn.TurnMoveRequest;
import com.ddd.tictactoe.game.model.turn.TurnMoveResponse;
import com.ddd.tictactoe.game.proxy.BoardProxy;
import com.ddd.tictactoe.game.proxy.PlayerProxy;
import com.ddd.tictactoe.game.proxy.TurnProxy;
import com.ddd.tictactoe.game.repository.Games;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private Games games;
    private BoardProxy boardProxy;
    private TurnProxy turnProxy;
    private PlayerProxy playerProxy;

    public GameService(Games games, BoardProxy boardProxy, TurnProxy turnProxy, PlayerProxy playerProxy) {
        this.games = games;
        this.boardProxy = boardProxy;
        this.turnProxy = turnProxy;
        this.playerProxy = playerProxy;
    }

    public NewGame newGame(NewGameRequest request) {

        String idGame = java.util.UUID.randomUUID().toString();

        Player playerX = playerProxy.createPlayer(
                new PlayerRequest(request.playerX(), PlayerType.valueOf(request.playerXType()).toString()));
        Player playerO = playerProxy.createPlayer(
                new PlayerRequest(request.playerO(), PlayerType.valueOf(request.playerOType()).toString()));

        NewBoardResponse boardResponse = boardProxy
                .createBoard(new NewBoardRequest(idGame, playerX.id(), playerO.id()));

        NewTurnRequest turnRequest = new NewTurnRequest(playerX.id(), playerO.id(), idGame);
        NewTurnResponse turnResponse = turnProxy.nextTurn(turnRequest);

        Game game = games.addGame(new Game(idGame, playerX.id(), playerO.id(), GameStatus.CREATED,
                boardResponse.idBoard(), turnResponse.idTurn()));

        return new NewGame(game.id(), playerX, playerO);

    }

    public ResponseBoardStatus getGameStatus(String idGame) {
        return boardProxy.getBoardStatus(idGame);
    }

    public List<Game> getAllGames() {
        return games.getGames();
    }

    public TurnMoveResponse makeMove(String gameId, TurnMoveRequest request) {
        return turnProxy.makeMove(gameId, request);
    }

    public Response setNextMove(String gameId, SetCoordinateRequest nextMove) {
        Response response = playerProxy.setNextMove(gameId, nextMove);
        return response;
    }

    public Board getBoard(String idGame) {
        return boardProxy.getBoard(idGame);
    }

}
