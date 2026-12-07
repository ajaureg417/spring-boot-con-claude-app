package com.alexis.course.claude.springboot.controller;

import com.alexis.course.claude.springboot.models.UserDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SequencedMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Hello", description = "Endpoint de ejemplo")
public class IndexController {

	@GetMapping("/hello")
	@Operation(summary = "Saludo", description = "Devuelve un saludo con la fecha y hora actual")
	public Map<String, Object> hello(
			@Parameter(description = "Nombre a saludar") @RequestParam(defaultValue = "Mundo") String name) {
		// LinkedHashMap conserva el orden de insercion, asi el JSON siempre sale en este orden
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("message", "Hola, " + name + "!");
		body.put("timestamp", LocalDateTime.now().toString());
		return body;
	}

	@GetMapping(value = "/user", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Datos del usuario",
			description = "Devuelve un mensaje, la fecha y hora, y los datos del usuario anidados en 'user'")
	public Map<String, Object> handler(
			@Parameter(description = "Nombre del usuario") @RequestParam String nombre,
			@Parameter(description = "Apellido del usuario") @RequestParam String apellido,
			@Parameter(description = "Email del usuario") @RequestParam String email) {
		// Map inmutable que conserva el orden: nombre, apellido, email
		SequencedMap<String, Object> userData = new LinkedHashMap<>();
		userData.put("nombre", nombre);
		userData.put("apellido", apellido);
		userData.put("email", email);
		Map<String, Object> user = Collections.unmodifiableSequencedMap(userData);

		Map<String, Object> body = new LinkedHashMap<>();
		body.put("message", "Datos del usuario obtenidos correctamente");
		body.put("timestamp", LocalDateTime.now().toString());
		body.put("user", user);
		return body;
	}

	@GetMapping(value = "/user-dto", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Datos del usuario (DTO)",
			description = "Igual que /user, pero los datos del usuario se devuelven con la clase UserDTO")
	public Map<String, Object> handlerDto(
			@Parameter(description = "Nombre del usuario") @RequestParam String nombre,
			@Parameter(description = "Apellido del usuario") @RequestParam String apellido,
			@Parameter(description = "Email del usuario") @RequestParam String email) {
		UserDTO user = new UserDTO(nombre, apellido, email);

		Map<String, Object> body = new LinkedHashMap<>();
		body.put("message", "Datos del usuario obtenidos correctamente");
		body.put("timestamp", LocalDateTime.now().toString());
		body.put("user", user);
		return body;
	}

}
