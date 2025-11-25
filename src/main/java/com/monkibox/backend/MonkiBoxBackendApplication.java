package com.monkibox.backend;

import com.monkibox.backend.model.User;
import com.monkibox.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MonkiBoxBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(MonkiBoxBackendApplication.class, args);
	}

	// Creamos el usuario de admin siempre al iniciar el backend
	@Bean
	CommandLineRunner initData(UserRepository userRepository) {
		return args -> {
			// Verificamos si ya existe para no duplicarlo
			if (userRepository.findByEmail("admin@monkibox.com").isEmpty()) {
				User admin = new User();
				admin.setEmail("admin@monkibox.com");
				admin.setPassword("admin123");
				admin.setRole("ADMIN");

				userRepository.save(admin);
				System.out.println("👑 ¡Usuario ADMIN creado automáticamente: admin@monkibox.com / admin123!");
			}
		};
	}
}
