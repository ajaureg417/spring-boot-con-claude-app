package com.alexis.course.claude.springboot.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Hello", description = "Endpoint de ejemplo")
public class IndexController {

	@GetMapping("/hello")
	@Operation(summary = "Saludo", description = "Devuelve un saludo con la fecha y hora actual")
	public Map<String, Object> hello(
			@Parameter(description = "Nombre a saludar") @RequestParam(defaultValue = "Mundo") String name) {
		return Map.of(
				"message", "Hola, " + name + "!",
				"timestamp", LocalDateTime.now().toString());
	}

}
