package ru.netology.srvconf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class SrvconfApplication {

	public static void main(String[] args) {
		SpringApplication.run(SrvconfApplication.class, args);
	}

}
