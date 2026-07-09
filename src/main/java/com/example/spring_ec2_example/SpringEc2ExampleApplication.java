package com.example.spring_ec2_example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableAutoConfiguration
@EnableJpaRepositories(basePackages = "com.example.spring_ec2_example.repository")
public class SpringEc2ExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringEc2ExampleApplication.class, args);
	}

}
