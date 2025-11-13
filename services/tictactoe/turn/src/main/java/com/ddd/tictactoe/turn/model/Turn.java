package com.ddd.tictactoe.turn.model;

public class Turn {
    private String id;
    private String gameId;
    private String playerIdX;
    private String playerIdO;
    private Mark lastMarkMove;

    // All-args constructor
    public Turn(String id, String gameId, String playerIdX, String playerIdO, Mark lastMarkMove) {
        this.id = id;
        this.gameId = gameId;
        this.playerIdX = playerIdX;
        this.playerIdO = playerIdO;
        this.lastMarkMove = lastMarkMove;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getPlayerIdX() {
        return playerIdX;
    }

    public void setPlayerIdX(String playerIdX) {
        this.playerIdX = playerIdX;
    }

    public String getPlayerIdO() {
        return playerIdO;
    }

    public void setPlayerIdO(String playerIdO) {
        this.playerIdO = playerIdO;
    }

    public Mark getLastMarkMove() {
        return lastMarkMove;
    }

    public void setLastMarkMove(Mark lastMarkMove) {
        this.lastMarkMove = lastMarkMove;
    }

    

    @Override
    public String toString() {
        return "Turn{" +
                "id='" + id + '\'' +
                ", gameId='" + gameId + '\'' +
                ", playerIdX='" + playerIdX + '\'' +
                ", playerIdO='" + playerIdO + '\'' +
                ", lastMarkMove=" + lastMarkMove +
                '}';
    }
}
