package com.employee_mngment.app;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.employee_mngment.app.console.ConsoleRunner;


@SpringBootApplication
public class AppApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppApplication.class, args);
	}
	
	@Bean 
	public CommandLineRunner runner(ConsoleRunner consoleRunner) {
			return args -> {
				consoleRunner.run();
			};
	}
}
