package com.example.langchain4j_server.service;

import com.example.langchain4j_server.assistant.TicTacToeAssistant;
import com.example.langchain4j_server.model.Mark;
import com.example.langchain4j_server.model.NextMove;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class TicTacToeAIService {

    private final TicTacToeAssistant assistant;

    public TicTacToeAIService(TicTacToeAssistant assistant) {
        this.assistant = assistant;
    }

    public NextMove getNextMove(Mark[][] board, String player) {
        String boardString = formatBoard(board);
        System.out.println("\n\n\n Board: " + boardString);
        NextMove nextMove = assistant.nextMove(boardString, player);
        System.out.println("\n\n\n Next move: " + nextMove);
        return nextMove;
    }

    public NextMove getNextDumbMove(Mark[][] board, String player) {
        String boardString = formatBoard(board);
        System.out.println("\n\n\n Board: " + boardString);
        return assistant.nextDumbMove(boardString, player);
    }

    private String formatBoard(Mark[][] board) {
        StringBuilder sb = new StringBuilder();
        sb.append("row 0: ");
        int row = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                String position = "(" + i + "," + j + ")=" + board[i][j];
                sb.append(position).append("\n");
            }
            if (row < 2) {
                sb.append("\n" + " row " + (++row) + ": ");
            }
        }
        return sb.toString();
    }
}
