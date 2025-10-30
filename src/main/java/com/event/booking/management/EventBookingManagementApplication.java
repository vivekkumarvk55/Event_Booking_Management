package com.event.booking.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication

public class EventBookingManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventBookingManagementApplication.class, args);
		System.out.println("hello world");
	}

}
