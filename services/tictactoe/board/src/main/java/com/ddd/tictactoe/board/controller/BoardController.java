package com.ddd.tictactoe.board.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddd.tictactoe.board.model.Coordinate;
import com.ddd.tictactoe.board.model.IsFullResponse;
import com.ddd.tictactoe.board.model.Mark;
import com.ddd.tictactoe.board.model.MoveRequest;
import com.ddd.tictactoe.board.model.MoveResponse;
import com.ddd.tictactoe.board.model.NewBoardRequest;
import com.ddd.tictactoe.board.model.NewBoardResponse;
import com.ddd.tictactoe.board.model.ResponseBoardStatus;
import com.ddd.tictactoe.board.model.ResponseCodes;
import com.ddd.tictactoe.board.repository.Board;
import com.ddd.tictactoe.board.service.BoardService;

@RestController
@RequestMapping("/board")
public class BoardController {

    private static final Logger log = LoggerFactory.getLogger(BoardController.class);

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @PostMapping("/new")
    public NewBoardResponse newBoard(@RequestBody NewBoardRequest request) {
        Board board = boardService.createBoard(request);
        return new NewBoardResponse(ResponseCodes.OK, "Board created", board.id());
    }

    @PostMapping("/move/{idGame}")
    public ResponseEntity<MoveResponse> move(
            @PathVariable String idGame,
            @RequestBody MoveRequest request) {

        ResponseCodes response = boardService.makeMove(Mark.valueOf(request.mark()),
                new Coordinate(request.row(), request.col()), idGame);
        if (response != ResponseCodes.OK) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new MoveResponse(response.toString(), "Error making move"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new MoveResponse(response.toString(), "Move made"));

    }

    @GetMapping("/{idGame}")
    public Board getBoard(@PathVariable String idGame) {
        return boardService.getBoard(idGame);
    }

    @GetMapping("/winner/{idGame}")
    public String getWinner(@PathVariable String idGame) {
        Board board = boardService.getBoard(idGame);
        return boardService.getWinner(board).toString();
    }

    @GetMapping("/full/{idGame}")
    public IsFullResponse isFull(@PathVariable String idGame) {
        Board board = boardService.getBoard(idGame);
        return new IsFullResponse(boardService.isFull(board));
    }

    @GetMapping("/status/{idGame}")
    public ResponseBoardStatus ResponseBoardStatus(@PathVariable String idGame) {
        return new ResponseBoardStatus(boardService.getGameStatus(idGame));
    }

    @GetMapping("/all")
    public Iterable<Board> getAllBoards() {
        return boardService.getAllBoards();
    }

}
