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


//all frontend connect to api-gateway
//proxy is used on client side while reverse proxy is used on server side
//network policy: don't allow pods to talk to each other
//fish shell for bash
//pods run when we run the application
//we configure the names in shell on running then set it in our yml files .

//in temrinal(intellij) cd k8s ,1. k apply -f runner-pods.yml 2.k apply -f infra.yml
//fabric8 is to manage the code directly from you prog

//generally for reverse proxy we use : api gateway in microservices but for monolith when we don't how many pods may k8 would run we use node.js for reverse proxy.

//**steps to run the application -->

//run the kubernetes cluster in your machine, check name space etc.

//ingress rule for one pod to talk to other pods and reverse proxy to talk to other pods

//creating ingress for every service is not scalable os we used reverse proxy