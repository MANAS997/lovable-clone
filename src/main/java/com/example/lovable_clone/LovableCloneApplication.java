package com.example.lovable_clone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LovableCloneApplication {

	public static void main(String[] args) {
		SpringApplication.run(LovableCloneApplication.class, args);
	}

}
//along with version and sdk version etc.removed jpa dependency etc.At last in cmd+, i applied mvn wrapped in buildtools, once changed it to mnv3 again back to mvn wrapper and it worked 