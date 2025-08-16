package com.tabeldata.bootcamp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;

@SpringBootApplication
public class Bootcamp2019Application {

	public static void main(String[] args) {
		SpringApplication.run(Bootcamp2019Application.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(PendudukRepositori repository) {
		return args -> {
			repository.save(new Penduduk("NIP001", "Budi Santoso", LocalDate.of(1990, 1, 5), "Bandung"));
            repository.save(new Penduduk("NIP002", "Siti Aminah", LocalDate.of(1992, 3, 12), "Jakarta"));
            repository.save(new Penduduk("NIP003", "Andi Wijaya", LocalDate.of(1988, 7, 21), "Surabaya"));
            repository.save(new Penduduk("NIP004", "Rina Kurnia", LocalDate.of(1995, 11, 3), "Medan"));
            repository.save(new Penduduk("NIP005", "Dina A", LocalDate.of(2000, 8, 16), "Yogyakarta"));
		};
	}
} 