package com.vizsga.lumi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class LumiApplication {

	public static void main(String[] args) {
		SpringApplication.run(LumiApplication.class, args);
	}

}
