package com.connect.appconnect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:messages.properties")
public class AppconnectApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppconnectApplication.class, args);
	}

}
