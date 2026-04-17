-- Script de inicialización de la base de datos de Biblioteca
-- Ejecutar después de crear la base de datos y antes de iniciar la aplicación

-- Crear secuencias
CREATE SEQUENCE IF NOT EXISTS seq_rol START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE IF NOT EXISTS seq_usuario START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE IF NOT EXISTS seq_libro START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE IF NOT EXISTS seq_prestamo START WITH 1 INCREMENT BY 1;

-- Insertar roles
INSERT INTO tm_rol (niid_rol, snom_rol, sdescripcion, nestado) 
VALUES (nextval('seq_rol'), 'ADMIN', 'Administrador del sistema con acceso total', 1);

INSERT INTO tm_rol (niid_rol, snom_rol, sdescripcion, nestado) 
VALUES (nextval('seq_rol'), 'USUARIO', 'Usuario regular con acceso limitado a consultas', 1);

-- Crear usuario ADMIN (contraseña: admin123 - encriptada con BCrypt)
INSERT INTO tm_usuario (niid_usuario, snombre, sapellido, semail, susername, spassword, scodigo_estudiante, niid_rol, nestado, dfecha_creacion) 
VALUES (nextval('seq_usuario'), 'Admin', 'Sistema', 'admin@biblioteca.edu.pe', 'admin', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy2QSWM', NULL, 1, 1, NOW());

-- Insertar libros de ejemplo
INSERT INTO tm_libro (niid_libro, stitle, sautor, sisbn, sdescripcion, seditorial, nano_publicacion, sgenero, ncopias_totales, ncopias_disponibles, nestado, dfecha_creacion) 
VALUES (nextval('seq_libro'), 'Clean Code', 'Robert C. Martin', '978-0132350884', 'Una guía práctica para escribir código limpio y mantenible', 'Prentice Hall', 2008, 'Programación', 5, 5, 1, NOW());

INSERT INTO tm_libro (niid_libro, stitle, sautor, sisbn, sdescripcion, seditorial, nano_publicacion, sgenero, ncopias_totales, ncopias_disponibles, nestado, dfecha_creacion) 
VALUES (nextval('seq_libro'), 'Design Patterns', 'Gang of Four', '978-0201633610', 'Elementos reutilizables de software orientado a objetos', 'Addison-Wesley', 1994, 'Programación', 3, 3, 1, NOW());

INSERT INTO tm_libro (niid_libro, stitle, sautor, sisbn, sdescripcion, seditorial, nano_publicacion, sgenero, ncopias_totales, ncopias_disponibles, nestado, dfecha_creacion) 
VALUES (nextval('seq_libro'), 'The Pragmatic Programmer', 'Dave Thomas', '978-0201616224', 'De aprendiz a maestro en programación', 'Addison-Wesley', 1999, 'Programación', 4, 4, 1, NOW());

INSERT INTO tm_libro (niid_libro, stitle, sautor, sisbn, sdescripcion, seditorial, nano_publicacion, sgenero, ncopias_totales, ncopias_disponibles, nestado, dfecha_creacion) 
VALUES (nextval('seq_libro'), 'Refactoring', 'Martin Fowler', '978-0201485677', 'Mejorando el diseño del código existente', 'Addison-Wesley', 1999, 'Programación', 6, 6, 1, NOW());

INSERT INTO tm_libro (niid_libro, stitle, sautor, sisbn, sdescripcion, seditorial, nano_publicacion, sgenero, ncopias_totales, ncopias_disponibles, nestado, dfecha_creacion) 
VALUES (nextval('seq_libro'), 'Head First Java', 'Bert Bates', '978-0596009205', 'Una forma visual y atractiva de aprender Java', 'O''Reilly', 2003, 'Programación', 7, 7, 1, NOW());

-- Insertar usuario de prueba (contraseña: usuario123 - encriptada)
INSERT INTO tm_usuario (niid_usuario, snombre, sapellido, semail, susername, spassword, scodigo_estudiante, niid_rol, nestado, dfecha_creacion) 
VALUES (nextval('seq_usuario'), 'Juan', 'Pérez', 'juan@ejemplo.com', 'juan_perez', '$2a$10$KKN8VVIX1IOWQ9vHvGeLHODnEFOIXXkgYpC7mMl6K3vQvJ4c.Fv8O', 'EST-2024-001', 2, 1, NOW());

INSERT INTO tm_usuario (niid_usuario, snombre, sapellido, semail, susername, spassword, scodigo_estudiante, niid_rol, nestado, dfecha_creacion) 
VALUES (nextval('seq_usuario'), 'María', 'García', 'maria@ejemplo.com', 'maria_garcia', '$2a$10$nVfpYHBrGWNDSqjhX5tA4uvq.Z0U/7Jq6MN9PvU.0Wr.oQgJ5ZDQa', 'EST-2024-002', 2, 1, NOW());

-- Opcional: Insertar algunos préstamos de ejemplo
-- INSERT INTO tm_prestamo (niid_prestamo, niid_usuario, niid_libro, dfecha_prestamo, dfecha_devolucion_esperada, sestado_prestamo, nestado, dfecha_creacion)
-- VALUES (nextval('seq_prestamo'), 2, 1, CURRENT_DATE, CURRENT_DATE + INTERVAL '14 days', 'ACTIVO', 1, NOW());

-- Usuario admin: username=admin, password=admin123
-- Usuario ejemplo: username=juan_perez, password=usuario123
-- Usuario ejemplo: username=maria_garcia, password=usuario123
