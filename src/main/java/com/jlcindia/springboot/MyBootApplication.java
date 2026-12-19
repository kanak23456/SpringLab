package com.jlcindia.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyBootApplication {

	public static void main(String[] args) {
		System.out.println("Boot App -Begin");
		SpringApplication.run(MyBootApplication.class, args);
		System.out.println("Boot App -End");

	}
}
