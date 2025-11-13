package com.ddd.tictactoe.turn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TurnApplication {

    public static void main(String[] args) {
        SpringApplication.run(TurnApplication.class, args);
    }
}
