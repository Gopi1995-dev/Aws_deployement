package com.example.AWS_Deployement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AwsDeployementApplication {

	public static void main(String[] args) {
		SpringApplication.run(AwsDeployementApplication.class, args);
		System.out.println("Deployment is running");
	}

}
