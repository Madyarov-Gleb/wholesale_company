package com.github.MadyarovGleb.wholesale.company;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class WholesaleCompanyApplication {

	public static void main(String[] args) {
		SpringApplication.run(WholesaleCompanyApplication.class, args);
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		System.out.println("Admin: " + encoder.encode("password"));
	}

}
