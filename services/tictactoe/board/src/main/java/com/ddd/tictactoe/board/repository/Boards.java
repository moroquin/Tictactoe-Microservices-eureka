package com.ddd.tictactoe.board.repository;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.ddd.tictactoe.board.model.Mark;
import com.ddd.tictactoe.board.model.NewBoardRequest;

@Repository
public class Boards{
    private final Map<String, Board> boards = new HashMap<>();

    public Board createBoard(NewBoardRequest request) {
        Mark[][] board = new Mark[3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                board[i][j] = Mark.EMPTY;
            }
        }
        String idBoard = java.util.UUID.randomUUID().toString();
        Board newBoard = new Board(idBoard,request.idGame(),request.idPlayerX(),request.idPlayerO(),board);
        boards.put(request.idGame(), newBoard);
        return newBoard;
    }
    public Board getBoard(String idGame) {
        return boards.get(idGame);
    }
    public Iterable<Board> getAllBoards() {
        return boards.values();
    }
}