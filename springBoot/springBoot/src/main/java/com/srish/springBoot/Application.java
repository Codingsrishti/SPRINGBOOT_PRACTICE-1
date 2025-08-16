package com.srish.springBoot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	private final PaymentService payPaymentService;
	public Application(PaymentService payPaymentService){
		this.payPaymentService = payPaymentService;
	}

	@Override
	public void run(String... args) throws Exception{
		String payment = payPaymentService.pay();
		System.out.println("Payment done : "+payment);
	}

}
