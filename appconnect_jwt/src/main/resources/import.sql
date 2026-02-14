-- Este archivo se ejecuta solo al iniciar la aplicación
INSERT INTO roles (name) VALUES ('ROLE_USER');
INSERT INTO roles (name) VALUES ('ROLE_ADMIN');
--Nota: Hibernate se encargará de crear los IDs (1 y 2) automáticamente.