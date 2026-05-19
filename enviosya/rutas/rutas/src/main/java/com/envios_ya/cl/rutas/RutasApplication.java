package com.envios_ya.cl.rutas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class RutasApplication {
	public static void main(String[] args) {
		SpringApplication.run(RutasApplication.class, args);
	}
}