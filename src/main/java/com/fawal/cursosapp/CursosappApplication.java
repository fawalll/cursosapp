package com.fawal.cursosapp;

import com.fawal.cursosapp.model.Curso;
import com.fawal.cursosapp.model.Profesor;
import com.fawal.cursosapp.repository.CursoRepository;
import com.fawal.cursosapp.repository.ProfesorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CursosappApplication {

    public static void main(String[] args) {
        SpringApplication.run(CursosappApplication.class, args);
    }

    @Bean
    public CommandLineRunner cargarDatosIniciales(ProfesorRepository profesorRepo,
                                                   CursoRepository cursoRepo) {
        return args -> {
            // Solo cargar datos si las tablas están vacías
            if (profesorRepo.count() == 0) {

                // ── 10 Profesores iniciales ──────────────────────────────────────
                Profesor p1 = profesorRepo.save(new Profesor("Carlos",    "Martínez López",   "Programación Web",       4.8));
                Profesor p2 = profesorRepo.save(new Profesor("Ana",       "García Fernández",  "Diseño UX/UI",           4.6));
                Profesor p3 = profesorRepo.save(new Profesor("Luis",      "Pérez Sánchez",    "Bases de Datos",         4.7));
                Profesor p4 = profesorRepo.save(new Profesor("María",     "González Ruiz",    "Inteligencia Artificial",4.9));
                Profesor p5 = profesorRepo.save(new Profesor("Javier",    "López Torres",     "Ciberseguridad",         4.5));
                Profesor p6 = profesorRepo.save(new Profesor("Laura",     "Rodríguez Díaz",   "Marketing Digital",      4.4));
                Profesor p7 = profesorRepo.save(new Profesor("Pablo",     "Hernández Moreno", "DevOps y Cloud",         4.8));
                Profesor p8 = profesorRepo.save(new Profesor("Sofía",     "Jiménez Castro",   "Desarrollo Móvil",       4.6));
                Profesor p9 = profesorRepo.save(new Profesor("Diego",     "Álvarez Vega",     "Fotografía Digital",     4.3));
                Profesor p10= profesorRepo.save(new Profesor("Elena",     "Romero Blanco",    "Diseño Gráfico",         4.7));

                // ── 10 Cursos iniciales ──────────────────────────────────────────
                cursoRepo.save(new Curso("Java para Principiantes",             "Programación",  29.99,  40, p1));
                cursoRepo.save(new Curso("Spring Boot con JPA y MySQL",          "Programación",  49.99,  60, p1));
                cursoRepo.save(new Curso("Diseño de Interfaces con Figma",       "Diseño",        34.99,  30, p2));
                cursoRepo.save(new Curso("SQL Avanzado y Optimización",          "Bases de Datos",39.99,  25, p3));
                cursoRepo.save(new Curso("Machine Learning con Python",          "IA",            59.99,  80, p4));
                cursoRepo.save(new Curso("Hacking Ético y Pentesting",           "Seguridad",     54.99,  50, p5));
                cursoRepo.save(new Curso("SEO y Posicionamiento Web",            "Marketing",     24.99,  20, p6));
                cursoRepo.save(new Curso("Docker y Kubernetes desde Cero",       "DevOps",        44.99,  45, p7));
                cursoRepo.save(new Curso("Desarrollo de Apps con Flutter",       "Móvil",         49.99,  55, p8));
                cursoRepo.save(new Curso("Fotografía de Retrato Profesional",    "Fotografía",    19.99,  15, p9));
                cursoRepo.save(new Curso("Illustrator para Diseñadores",         "Diseño",        29.99,  35, p10));
                cursoRepo.save(new Curso("React.js: de Cero a Experto",          "Programación",  44.99,  70, p1));

                System.out.println("✅ Datos iniciales cargados correctamente.");
            } else {
                System.out.println("ℹ️  Los datos iniciales ya existen, no se vuelven a cargar.");
            }
        };
    }
}
