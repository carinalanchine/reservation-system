package br.com.eclipse.eclipsehotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class EclipseHotelApplication {
	public static void main(String[] args) {
		SpringApplication.run(EclipseHotelApplication.class, args);
	}
}
