package com.envios_ya.cl.repartidores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class RepartidoresApplication {
	public static void main(String[] args) {
		SpringApplication.run(RepartidoresApplication.class, args);
	}
}