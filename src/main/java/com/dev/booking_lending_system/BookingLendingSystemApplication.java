package com.dev.booking_lending_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class BookingLendingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookingLendingSystemApplication.class, args);
	}

}
