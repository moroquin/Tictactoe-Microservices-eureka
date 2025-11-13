package com.ddd.tictactoe.game;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TttGameApplication {

	public static void main(String[] args) {
		SpringApplication.run(TttGameApplication.class, args);
	}

}
