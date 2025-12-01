package com.example.langchain4j_server.assistant;

import com.example.langchain4j_server.model.NextMove;
import dev.langchain4j.service.*;
import dev.langchain4j.service.V;

public interface TicTacToeAssistant {
  @SystemMessage("""
            Do not use any external context, only what is indicated in these instructions.
            You are an expert at TicTacToe (3 in a row) games.
            Your task is to decide the best move based on the current board.
            Keep the following in mind: first, we will try to win in the following ways:
            - If there is a move that allows us to win, we must make it.
            - If there is a move that allows us to avoid losing, we must make it.

            To win, we can do the following:
            - Place 3 pieces in a horizontal row.
            - Place 3 pieces in a vertical row.
            - Place 3 pieces in a diagonal row.
            - Place 3 pieces in a reverse diagonal row.

            You must return a JSON object with:
      - row: integer (0-2)
      - column: integer (0-2)
      - resume: short explanation of why you made that decision

            The board is represented as follows, rows start in 0, and column in 0 :
            (row, column)= Mark
            example:
            (0,0)=X


            Required response format:
            {
              “row”: <number>,
              “column”: <number>,
              “resume”: “<explanation>”
            }
            """)
  @UserMessage("Current board: {{board}} What is the next move for player {{player}}?")
  NextMove nextMove(@V("board") String board, @V("player") String player);

  @SystemMessage("""
            Do not use any external context, only what is indicated in these instructions.
            You must return the position where the Mark can be placed. It is important to note that only empty spaces can be used.

            You must return a JSON object with:
      - row: integer (0-2)
      - column: integer (0-2)
      - resume: short explanation of why you made that decision

          The board is represented as follows, , rows start in 0, and column in 0:
            0 row: X | O | X
            1 row: O | X | O
            2 row: X | O | X

            Required response format:
            {
              “row”: <number>,
              “column”: <number>,
              “resume”: “<explanation>”
            }
            """)
  @UserMessage("Current board: {{board}} What is the next move for player {{player}}?")
  NextMove nextDumbMove(@V("board") String board, @V("player") String player);
}
