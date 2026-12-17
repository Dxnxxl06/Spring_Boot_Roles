# Spring Boot Roles

Aplicación web con **Spring Boot 4 y Thymeleaf** que sirve vistas del lado del servidor. Es un ejercicio de Spring MVC: controladores, paso de datos a las vistas con `Model` y un formulario de usuarios con selección de rol.

## Qué incluye

| Ruta | Descripción |
|---|---|
| `/` | Página de inicio |
| `/hashmap` | Muestra cómo pasar un `Map` desde el controlador a la vista y recorrerlo con Thymeleaf (`th:text`, `th:each`) |
| `/usuarios/form` | Formulario de usuario (nombre, apellido, usuario, contraseña y rol). Los roles `ADMIN`, `USUARIO` e `INVITADO` se cargan desde el controlador con `@ModelAttribute` y se enlazan al formulario con `th:object` / `th:field` |
| `/usuarios` | Lista de usuarios registrados (patrón *Post/Redirect/Get* tras enviar el formulario) |

## Estructura

```
src/main/java/com/daniel/startproject/
├── controllers/   HomeController, HashMapController, UsuarioController
└── domain/        UsersAuth (modelo del formulario)
src/main/resources/templates/   index.html, hashmap.html, formulario.html
```

## Cómo ejecutarlo

Requisitos: **JDK 17+** (Maven viene incluido con el wrapper).

```bash
./mvnw spring-boot:run
```

Abre <http://localhost:8080>. Para cambiar el puerto: `./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081`.

## Estado del proyecto

Es una base de aprendizaje. Los usuarios registrados se guardan **solo en memoria** (se pierden al reiniciar) y la contraseña **se descarta**: el ejercicio no la almacena ni la muestra. El driver de PostgreSQL ya está en el `pom.xml` para el siguiente paso (JPA y autenticación con Spring Security).

Para ver un proyecto Spring Boot completo, con base de datos, autenticación por roles y pruebas, revisa [Ferreteria-app](https://github.com/Dxnxxl06/Ferreteria-app).

## Tecnologías

Java 17 · Spring Boot 4 · Spring MVC · Thymeleaf · Maven
