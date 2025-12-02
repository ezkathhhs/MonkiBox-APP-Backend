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
			// 1. ADMIN (Ya lo tienes)
			if (userRepository.findByEmail("admin@monkibox.com").isEmpty()) {
				User admin = new User();
				admin.setEmail("admin@monkibox.com");
				admin.setPassword("admin123");
				admin.setRole("ADMIN");

				userRepository.save(admin);
				System.out.println("👑 ¡Usuario ADMIN creado automáticamente: admin@monkibox.com / admin123!");
			}

			// 2. SOPORTE (NUEVO)
			if (userRepository.findByEmail("soporte@monkibox.com").isEmpty()) {
				User support = new User();
				support.setEmail("soporte@monkibox.com");
				support.setPassword("soporte123");
				support.setRole("SUPPORT"); // Rol nuevo

				userRepository.save(support);
				System.out.println("🛠️ ¡Usuario SOPORTE creado automaticamente: soporte@monkibox.com / soporte123!");
			}
		};
	}
}
