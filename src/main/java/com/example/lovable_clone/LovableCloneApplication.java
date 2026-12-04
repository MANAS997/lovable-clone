package com.example.lovable_clone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LovableCloneApplication {

	public static void main(String[] args) {
		SpringApplication.run(LovableCloneApplication.class, args);
	}

}
//along with version and sdk version etc.removed jpa dependency etc.At last in cmd+, i applied mvn wrapped in build tools, once changed it to mnv3 again back to mvn wrapper and it worked
//since lombok, test-compile part gets added in the pom,so for good compilation we need to add dependency in annotation processor of both compile and test compile
/*use to send the request to stripe
OkHttp → Stripe API ko request bhejega.
Stripe → Response return karega.
HTTP Status → Batayega request successful thi ya nahi.*/