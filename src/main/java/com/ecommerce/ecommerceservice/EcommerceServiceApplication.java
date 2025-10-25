package com.ecommerce.ecommerceservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages  = "com.ecommerce.ecommerceservice")
@EnableJpaRepositories(basePackages = "com.ecommerce.ecommerceservice")
@EntityScan(basePackages = "com.ecommerce.ecommerceservice")
public class EcommerceServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceServiceApplication.class, args);
	}

}
