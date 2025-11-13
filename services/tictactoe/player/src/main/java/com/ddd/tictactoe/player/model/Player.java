package com.ddd.tictactoe.player.model;

public class Player {
    private String id;
    private String name;
    private PlayerType type;
    private Coordinate nextMove;
    private boolean isNextMoveSet;
 
    public Player(String id, String name, PlayerType type, Coordinate nextMove, boolean isNextMoveSet) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.nextMove = nextMove;
        this.isNextMoveSet = isNextMoveSet;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PlayerType getType() {
        return type;
    }

    public void setType(PlayerType type) {
        this.type = type;
    }

    public Coordinate getNextMove() {
        return nextMove;
    }

    public void setNextMove(Coordinate nextMove) {
        this.nextMove = nextMove;
    }

    public boolean isNextMoveSet() {
        return isNextMoveSet;
    }

    public void setNextMoveSet(boolean nextMoveSet) {
        isNextMoveSet = nextMoveSet;
    }
    
    @Override
    public String toString() {
        return "PlayerDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", nextMove=" + nextMove +
                ", isNextMoveSet=" + isNextMoveSet +
                '}';
    }
}