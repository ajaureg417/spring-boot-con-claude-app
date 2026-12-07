# 1-spring-app

Proyecto base de **Spring Boot 4** con Java 25 para construir y documentar APIs REST.
Incluye Swagger UI para probar los endpoints desde el navegador, Actuator para monitorear la aplicación
y DevTools para que la app se reinicie sola al cambiar el código.

El proyecto se generó con [Spring Initializr](https://start.spring.io/) y se configura con `application.properties`.

## Tecnologías

| Tecnología | Versión | Para qué se usa |
|---|---|---|
| Java (JDK) | 25 | Lenguaje y plataforma |
| Spring Boot | 4.1.3 | Framework principal |
| Maven (wrapper incluido) | 3.10 | Compilación y dependencias |
| Spring Web (Web MVC) | — | API REST |
| Spring Boot DevTools | — | Reinicio automático y LiveReload |
| Spring Boot Actuator | — | Salud y métricas de la aplicación |
| SpringDoc OpenAPI | 3.2.1 | Documentación OpenAPI y Swagger UI |

## Requisitos

- **JDK 25** instalado, con `JAVA_HOME` apuntando a él.
- No hace falta instalar Maven: el proyecto trae el Maven Wrapper (`mvnw`).

Para comprobar con qué Java corre Maven:

```bash
./mvnw -v
```

Tiene que mostrar `Java version: 25...`.

## Cómo ejecutarlo

```bash
git clone https://github.com/<tu-usuario>/1-spring-app.git
cd 1-spring-app
./mvnw spring-boot:run
```

La aplicación arranca en `http://localhost:8080`.

Otros comandos útiles:

```bash
./mvnw test       # ejecutar los tests
./mvnw package    # generar el JAR en target/
java -jar target/1-spring-app-0.0.1-SNAPSHOT.jar
```

## Endpoints

### API REST (`/api/v1`)

| Método | Ruta | Parámetros | Descripción |
|---|---|---|---|
| GET | `/api/v1/hello` | `name` (opcional, por defecto `Mundo`) | Devuelve un saludo con la fecha y hora |
| GET | `/api/v1/user` | `nombre`, `apellido`, `email` (obligatorios) | Devuelve un mensaje, la fecha y hora, y los datos del usuario anidados en `user` (un `Map` inmutable). Responde siempre `application/json` con status 200; si falta un parámetro responde 400 |
| GET | `/api/v1/user-dto` | `nombre`, `apellido`, `email` (obligatorios) | Igual que `/api/v1/user`, pero la respuesta es un `MessageDTO` (`message`, `timestamp`, `user`) y el usuario un `UserDTO`, ambos `record` inmutables del paquete `models`. Misma respuesta JSON |
| GET | `/api/v1/user-response` | `nombre`, `apellido`, `email` (obligatorios) | Igual que `/api/v1/user-dto`, pero devuelve un `ResponseEntity<MessageDTO>`: el status 200 y el content type `application/json` se fijan desde el código. Misma respuesta JSON |

Los campos del JSON siempre salen en el mismo orden, el que se muestra en los ejemplos.

`GET /api/v1/hello?name=Alexis`

```json
{
  "message": "Hola, Alexis!",
  "timestamp": "2026-12-06T11:18:04.354067"
}
```

`GET /api/v1/user?nombre=Alexis&apellido=Jauregui&email=alexis@example.com`

```json
{
  "message": "Datos del usuario obtenidos correctamente",
  "timestamp": "2026-12-07T10:15:30.123456",
  "user": {
    "nombre": "Alexis",
    "apellido": "Jauregui",
    "email": "alexis@example.com"
  }
}
```

### Documentación y monitoreo

| URL | Descripción |
|---|---|
| http://localhost:8080/swagger-ui/index.html | Swagger UI: documentación y pruebas de la API |
| http://localhost:8080/v3/api-docs | Especificación OpenAPI en JSON |
| http://localhost:8080/actuator/health | Estado de la aplicación |
| http://localhost:8080/actuator/info | Información de la aplicación |
| http://localhost:8080/actuator/mappings | Rutas registradas |

## Estructura del proyecto

```
src/main/java/com/alexis/course/claude/springboot
├── Application.java       # Clase principal
├── config/                # Configuración (OpenAPI / Swagger)
├── controller/            # Controladores REST
├── entities/              # Entidades del dominio
├── models/                # DTOs y objetos de request/response
├── repositories/          # Acceso a datos
└── services/              # Lógica de negocio

src/main/resources
└── application.properties # Configuración de la aplicación
```

## Configuración

Toda la configuración está en `src/main/resources/application.properties`:

- **Aplicación:** nombre y puerto (`server.port=8080`).
- **DevTools:** reinicio automático al recompilar y LiveReload en el puerto `35729`.
- **SpringDoc:** rutas de Swagger UI (`/swagger-ui.html`) y de la especificación (`/v3/api-docs`).
  Solo se documentan las rutas que empiezan con `/api/**`. El título, la descripción y la versión de la API
  se leen de las propiedades `app.openapi.*`.
- **Actuator:** expone los endpoints `health`, `info`, `env`, `beans` y `mappings`.

## Recarga en caliente (DevTools)

Con la aplicación corriendo, la app se reinicia sola en unos segundos cada vez que se recompila el código:

- **VS Code / Eclipse:** basta con guardar el archivo.
- **IntelliJ IDEA:** `Ctrl+F9` (Build Project), o activar *Build project automatically* y
  *Allow auto-make to start even if developed application is currently running*.
- **Terminal:** `./mvnw compile`.
