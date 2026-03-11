package com.example.sectest;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
@RestController
public class SectestApplication {

	public static void main(String[] args) {
		SpringApplication.run(SectestApplication.class, args);
		
		SectestApplication sa= new SectestApplication();
		sa.sayHello();
	}


	@GetMapping("/hello")
	private String sayHello() {

		return "Hello";
	}

}
