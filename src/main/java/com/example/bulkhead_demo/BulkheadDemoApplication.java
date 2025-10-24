package com.example.bulkhead_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class BulkheadDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(BulkheadDemoApplication.class, args);
	}

}
