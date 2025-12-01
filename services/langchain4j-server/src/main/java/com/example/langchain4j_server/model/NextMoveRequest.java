package com.example.langchain4j_server.model;

public record NextMoveRequest(String player,Mark[][]board){}
