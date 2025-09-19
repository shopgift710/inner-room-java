package com.innerroom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication ( scanBasePackages = "com.innerroom.*")
public class InnerRoomServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InnerRoomServiceApplication.class, args);
	}

}
