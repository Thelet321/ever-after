package com.theeverafter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// The entry point of the whole backend - the only place with a main() method. 
// for how Spring builds every @Service/@Repository/@Controller bean once this runs.
@SpringBootApplication
public class EverAfterBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(EverAfterBackendApplication.class, args);
	}

}
