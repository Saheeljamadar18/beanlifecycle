package com.saheel.MODULE1.INTRODUCTION;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application implements CommandLineRunner {
	@Autowired
	PaymentService paymentService;
	public static void main(String[] args) {


		SpringApplication.run(Application.class, args);



	}

	@Override
	public void run(String... args) throws Exception {
		paymentService.pay();
	}
}
