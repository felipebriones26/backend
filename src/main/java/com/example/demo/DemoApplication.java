package com.example.demo;

import com.example.demo.model.Role;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
// Importamos manualmente la clase de encriptación
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner createAdminUser(UsuarioRepository usuarioRepository) {
        return args -> {
            // Revisa si el usuario admin ya existe
            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                System.out.println("--- Creando usuario ADMIN por defecto ---");
                Usuario admin = new Usuario();
                admin.setUsername("admin");

                // SOLUCIÓN: Usamos 'new BCryptPasswordEncoder()' directamente aquí
                // Esto evita el error de dependencia al arrancar
                admin.setPassword(new BCryptPasswordEncoder().encode("admin123"));

                admin.setEmail("admin@midominio.com");
                admin.setRole(Role.ADMINISTRADOR);

                usuarioRepository.save(admin);
                System.out.println("--- Usuario ADMIN creado: admin / admin123 ---");
            } else {
                System.out.println("--- El usuario ADMIN ya existe ---");
            }
        };
    }
}