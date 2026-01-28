package com.example.FirstSpringProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class FirstSpringProjectApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ac=SpringApplication.run(FirstSpringProjectApplication.class, args);
		Developer developer = ac.getBean(Developer.class);
		developer.develop();
	
	}

}
