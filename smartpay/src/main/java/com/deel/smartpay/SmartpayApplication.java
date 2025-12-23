package com.deel.smartpay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartpayApplication {

	public static void main(String[] args) {
		System.out.println("Application started");
		SpringApplication.run(SmartpayApplication.class, args);
		System.out.println("Application end");
		
	}

}

