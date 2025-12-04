package com.example.Back_TDBB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.Back_TDBB.model.entities.User;
import com.example.Back_TDBB.model.entities.Role;
import com.example.Back_TDBB.repository.UserRepository;


@SpringBootApplication
public class BackTdbbApplication implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(BackTdbbApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Email fijo para el administrador
		String adminEmail = "admin@admin.com";

		// Si no existe un usuario con ese correo, se crea
		if (!userRepository.existsByEmail(adminEmail)) {
			User admin = new User();
			admin.setName("Administrador");
			admin.setEmail(adminEmail);
			admin.setPassword("1234"); 
			admin.setRole(Role.ADMIN);

			userRepository.save(admin);

			System.out.println("ADMIN creado automáticamente:");
			System.out.println("Email: " + adminEmail);
			System.out.println("Password: 1234");
		} else {
			System.out.println("ADMIN ya existía, no se creó uno nuevo.");
		}
	}
}
