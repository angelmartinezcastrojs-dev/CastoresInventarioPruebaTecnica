package com.DesTiCastores.inventario;

import com.DesTiCastores.inventario.model.Rol;
import com.DesTiCastores.inventario.model.Usuario;
import com.DesTiCastores.inventario.repository.RolRepository;
import com.DesTiCastores.inventario.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class InventarioApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventarioApplication.class, args);
	}

	@Bean
	public CommandLineRunner inicializarDatos(
			RolRepository rolRepository,
			UsuarioRepository usuarioRepository,
			PasswordEncoder passwordEncoder) {

		return args -> {
			// Si la base de datos está vacía, creamos los roles y usuarios por defecto.
			// Esto evita tener que correr scripts SQL manuales en ambientes de desarrollo y QA locales.
			if (rolRepository.count() == 0) {

				Rol rolAdmin = new Rol();
				rolAdmin.setNombreRol("ADMIN");
				rolRepository.save(rolAdmin);

				Rol rolAlmacenista = new Rol();
				rolAlmacenista.setNombreRol("ALMACENISTA");
				rolRepository.save(rolAlmacenista);

				Usuario admin = new Usuario();
				admin.setNombre("Jefe de Almacén");
				admin.setCorreo("admin@empresa.com");
				admin.setContrasena(passwordEncoder.encode("admin123"));
				admin.setEstatus(1);
				admin.setRol(rolAdmin);
				usuarioRepository.save(admin);

				Usuario almacenista = new Usuario();
				almacenista.setNombre("Operador de Turno");
				almacenista.setCorreo("operador@empresa.com");
				almacenista.setContrasena(passwordEncoder.encode("opera123"));
				almacenista.setEstatus(1);
				almacenista.setRol(rolAlmacenista);
				usuarioRepository.save(almacenista);

				System.out.println("Usuarios iniciales de prueba (ADMIN y ALMACENISTA) creados correctamente.");
			}
		};
	}
}
