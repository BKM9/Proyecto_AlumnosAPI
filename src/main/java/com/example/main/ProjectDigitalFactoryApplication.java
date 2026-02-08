package com.example.main;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import org.springframework.core.env.Environment;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example"})
@EnableR2dbcRepositories(basePackages = "com.example.repository.repository")
public class ProjectDigitalFactoryApplication {

	private static final Logger LOGGER = LoggerFactory.getLogger(ProjectDigitalFactoryApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ProjectDigitalFactoryApplication.class, args);
	}

	@Bean
	ApplicationRunner applicationRunner(Environment environment) {
		return args -> {
			String port = environment.getProperty("server.port", "8080");
			LOGGER.info("\n----------------------------------------------------------\n" +
					"\tApplication '{}' \n" +
					"\tSwagger UI: \thttp://localhost:{}/webjars/swagger-ui/index.html\n" +
					"----------------------------------------------------------",
					environment.getProperty("spring.application.name", "ProjectDigitalFactory"), port);
		};
	}
}
