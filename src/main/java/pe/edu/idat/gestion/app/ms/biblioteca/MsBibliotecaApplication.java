package pe.edu.idat.gestion.app.ms.biblioteca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aplicación principal de la API de Gestión de Biblioteca Universitaria
 * 
 * Esta aplicación proporciona endpoints RESTful para la gestión integral de:
 * - Catálogo de libros
 * - Usuarios (estudiantes y administrativos)
 * - Préstamos y devoluciones de libros
 * - Control de acceso basado en roles (ADMIN, USUARIO)
 * - Autenticación mediante JWT
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@SpringBootApplication
public class MsBibliotecaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsBibliotecaApplication.class, args);
	}

}
