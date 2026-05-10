# CursosApp - Plataforma de Cursos Online

Práctica UT8 del módulo de Programación (DAW 2025-2026) en IES Pío Baroja.

Aplicación web con Spring Boot, JPA/Hibernate, Thymeleaf y MySQL para gestionar cursos y profesores online.

**Autor:** Mohamed Abdelfattah Elfawal  
**Profesor:** Juan Antonio García

## URL en producción

https://cursosapp-production.up.railway.app/inicio

## Tecnologías

- Java 17 + Spring Boot 3.2.5
- JPA/Hibernate + MySQL
- Thymeleaf + Bootstrap 5
- Desplegado en Railway

## Requisitos para ejecutar en local

- Java 17
- Maven
- MySQL 8

## Instalación

1. Clonar el repositorio
2. Ejecutar `schema.sql` en MySQL
3. Editar `src/main/resources/application.properties` con tus credenciales de BD
4. Ejecutar `mvn spring-boot:run`
5. Abrir `http://localhost:8080/inicio`

## Endpoints

| Endpoint | Método |
|----------|--------|
| /inicio | GET |
| /listadoCurso | GET |
| /listadoProfesor | GET |
| /altaCurso | GET, POST |
| /altaProfesor | GET, POST |

## Variables de entorno en Railway

- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `PORT`
