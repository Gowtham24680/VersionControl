package com.example.neoteric;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class NeotericApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(NeotericApplication.class, args);
		Environment ev = context.getEnvironment();
		System.out.println("Application '" + ev.getProperty("name"));

	}

}
