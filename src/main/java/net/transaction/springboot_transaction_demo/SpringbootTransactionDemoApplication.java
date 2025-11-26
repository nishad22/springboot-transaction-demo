package net.transaction.springboot_transaction_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring boot automatically enable transaction management
 * Hnece no need to add @EnableTransactionManagement
 */
@SpringBootApplication
public class SpringbootTransactionDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootTransactionDemoApplication.class, args);
	}

}
