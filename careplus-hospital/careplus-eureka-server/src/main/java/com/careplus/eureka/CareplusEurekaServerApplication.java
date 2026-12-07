package com.careplus.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class CareplusEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CareplusEurekaServerApplication.class, args);
	}

}
