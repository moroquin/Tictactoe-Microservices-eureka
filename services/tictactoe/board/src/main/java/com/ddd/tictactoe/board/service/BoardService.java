
package com.ddd.tictactoe.board.service;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ddd.tictactoe.board.model.Coordinate;
import com.ddd.tictactoe.board.model.GameStatus;
import com.ddd.tictactoe.board.model.Mark;
import com.ddd.tictactoe.board.model.NewBoardRequest;
import com.ddd.tictactoe.board.model.ResponseCodes;
import com.ddd.tictactoe.board.repository.Board;
import com.ddd.tictactoe.board.repository.Boards;

@Service
public class BoardService {
    private static final Logger log = LoggerFactory.getLogger(BoardService.class);

    private final Boards boards;

    public BoardService(Boards boards) {
        this.boards = boards;
    }

    public Board createBoard(NewBoardRequest request) {
        Board board = boards.createBoard(request);
        return board;
    }

    public ResponseCodes makeMove(Mark mark, Coordinate coordinate, String idGame) {
        log.info("Making move on board for game: {}, mark: {}, coordinate: {},{}", 
                idGame, mark, coordinate.getRow(), coordinate.getCol());
        
        Board board = boards.getBoard(idGame);
        if (board == null) {
            log.warn("Board not found for game: {}", idGame);
            return ResponseCodes.BOARD_NOT_FOUND;
        }
        
        if (board.board()[coordinate.getRow()][coordinate.getCol()] != Mark.EMPTY) {
            log.warn("Spot already marked at {},{} for game: {}", 
                    coordinate.getRow(), coordinate.getCol(), idGame);
            return ResponseCodes.SPOT_ALREADY_MARKED;
        }
        
        board.board()[coordinate.getRow()][coordinate.getCol()] = mark;
        log.info("Move successful for game: {}", idGame);
        return ResponseCodes.OK;
    }

    public boolean isFull(Board board) {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if (board.board()[i][j] == Mark.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isWinner(Board board, Mark mark) {
        for(int i = 0; i < 3; i++) {
            if (board.board()[i][0] == mark && board.board()[i][1] == mark && board.board()[i][2] == mark) {
                return true;
            }
            if (board.board()[0][i] == mark && board.board()[1][i] == mark && board.board()[2][i] == mark) {
                return true;
            }
        }
        if (board.board()[0][0] == mark && board.board()[1][1] == mark && board.board()[2][2] == mark) {
            return true;
        }
        if (board.board()[0][2] == mark && board.board()[1][1] == mark && board.board()[2][0] == mark) {
            return true;
        }
        return false;
    }

    public Mark getWinner(Board board) {
        if (isWinner(board, Mark.X)) {
            return Mark.X;
        }
        if (isWinner(board, Mark.O)) {
            return Mark.O;
        }
        return Mark.EMPTY;
    }

    public Board getBoard(String idGame) {
        return boards.getBoard(idGame);
    }

    public Iterable<Board> getAllBoards() {
        return boards.getAllBoards();
    }

    public GameStatus getGameStatus(String idGame) {

        Board board = boards.getBoard(idGame);
        Mark winner = getWinner(board);
        if (winner != Mark.EMPTY) {
            return (Mark.X == winner) ? GameStatus.X_WON : GameStatus.O_WON;
        }
        if (isFull(board)){
            return GameStatus.DRAW;
        }

        return GameStatus.IN_PROGRESS;
    }
    
}
