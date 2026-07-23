package com.brmtech.diodare.lab_dio_dareyou;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Projeto Spring Boot gerado via Spring Initializr.
 * Os seguintes módulos foram selecionados:
 * - Spring Data JPA
 * - Spring Web
 * - H2 Database
 * - OpenFeign
 *
 * @author Rodz
 */

@EnableFeignClients
@SpringBootApplication
public class LabDioDareyouApplication {

	public static void main(String[] args) {
		SpringApplication.run(LabDioDareyouApplication.class, args);
	}

}
