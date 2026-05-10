# 🎓 CursosApp — Plataforma de Cursos Online

**Práctica UT8-RA9 · Módulo Programación · IES Pío Baroja DAW 2025-2026**  
**Autor:** Mohamed Abdelfattah Elfawal  
**Profesor:** Juan Antonio García  

---

## 📋 Descripción

Aplicación web desarrollada con **Spring Boot + JPA/Hibernate + Thymeleaf + MySQL** que gestiona una plataforma de cursos online. Permite listar, crear y visualizar **Cursos** y **Profesores** a través de una interfaz web con Bootstrap 5.

---

## 🚀 URL de Despliegue (Railway)

> 🔗 **[https://cursosapp-production.up.railway.app/inicio](https://cursosapp-production.up.railway.app/inicio)**

---

## ⚙️ Requisitos Previos

| Herramienta | Versión |
|-------------|---------|
| Java JDK | 17 |
| Maven | 3.9+ |
| MySQL | 8.0+ |
| Spring Boot | 3.2.5 |

---

## 📁 Estructura del Proyecto

```
cursosapp/
├── src/main/java/com/fawal/cursosapp/
│   ├── CursosappApplication.java   ← Main + CommandLineRunner
│   ├── model/
│   │   ├── Curso.java              ← Entidad JPA
│   │   └── Profesor.java           ← Entidad JPA
│   ├── repository/
│   │   ├── CursoRepository.java    ← JpaRepository
│   │   └── ProfesorRepository.java ← JpaRepository
│   └── controller/
│       └── CursosController.java   ← 5 endpoints
├── src/main/resources/
│   ├── templates/
│   │   ├── inicio.html             ← GET /inicio
│   │   ├── listadoCurso.html       ← GET /listadoCurso
│   │   ├── listadoProfesor.html    ← GET /listadoProfesor
│   │   ├── altaCurso.html          ← GET/POST /altaCurso
│   │   ├── altaProfesor.html       ← GET/POST /altaProfesor
│   │   └── error.html              ← Página de error personalizada
│   └── application.properties
├── schema.sql                      ← Script de creación de BD
├── system.properties               ← Versión Java para Railway
└── pom.xml
```

---

## 🛠️ Pasos para Ejecutarlo Localmente

### 1. Clonar el repositorio
```bash
git clone https://github.com/fawalll/cursosapp.git
cd cursosapp
```

### 2. Ejecutar el script SQL
Abre MySQL Workbench o tu cliente preferido y ejecuta:
```bash
mysql -u root -p < schema.sql
```

### 3. Configurar application.properties
Edita `src/main/resources/application.properties` con tus credenciales locales:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cursosdb
spring.datasource.username=cursosuser
spring.datasource.password=cursos1234
```

### 4. Arrancar la aplicación
```bash
mvn spring-boot:run
```

### 5. Abrir en el navegador
```
http://localhost:8080/inicio
```

---

## 🌐 Endpoints Disponibles

| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/inicio` | Página principal |
| GET | `/listadoCurso` | Tabla de todos los cursos |
| GET | `/listadoProfesor` | Tabla de todos los profesores |
| GET/POST | `/altaCurso` | Formulario de alta de curso |
| GET/POST | `/altaProfesor` | Formulario de alta de profesor |

---

## 🗄️ Entidades JPA

### Curso
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | Long (PK) | Autoincremental |
| titulo | String | Nombre del curso |
| categoria | String | Categoría temática |
| precio | Double | Precio en euros |
| duracionHoras | Integer | Duración en horas |
| profesor | Profesor (FK) | Profesor asignado |

### Profesor
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | Long (PK) | Autoincremental |
| nombre | String | Nombre del profesor |
| apellidos | String | Apellidos del profesor |
| especialidad | String | Área de especialización |
| valoracionMedia | Double | Valoración 0-5 |

---

## 📸 Capturas de Pantalla

*(Adjuntar capturas en el PDF de entrega)*

---

## ☁️ Despliegue en Railway

1. Subir el proyecto a GitHub
2. Crear nuevo proyecto en [railway.app](https://railway.app)
3. Conectar repositorio GitHub
4. Añadir servicio MySQL
5. Configurar variables de entorno:
   - `DATABASE_URL` → `${{MySQL.MYSQL_URL}}`
   - `MYSQLUSER` → `${{MySQL.MYSQLUSER}}`
   - `MYSQLPASSWORD` → `${{MySQL.MYSQLPASSWORD}}`
   - `PORT` → `8080`
6. Generar dominio desde Settings → Networking → Generate Domain
