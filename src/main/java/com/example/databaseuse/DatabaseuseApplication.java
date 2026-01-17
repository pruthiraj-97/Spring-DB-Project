package com.example.databaseuse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DatabaseuseApplication {
	public static void main(String[] args) {
		SpringApplication.run(DatabaseuseApplication.class, args);
	}

	@GetMapping("")
	public String startApplication(){
		return "welcome to springboot project";
	}

}
