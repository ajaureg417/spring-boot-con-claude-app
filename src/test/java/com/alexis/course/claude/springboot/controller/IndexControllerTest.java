package com.alexis.course.claude.springboot.controller;

import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Pruebas de integracion simuladas de {@link IndexController}.
 * <p>
 * {@code @WebMvcTest} levanta solo la capa web de Spring MVC (sin servidor real) y
 * {@link MockMvc} simula las peticiones HTTP contra el controlador.
 */
@WebMvcTest(IndexController.class)
class IndexControllerTest {

	private static final String URL = "/api/v1/hello";

	@Autowired
	private MockMvc mockMvc;

	@Test
	@DisplayName("GET sin parametro saluda a 'Mundo'")
	void saludaAMundoPorDefecto() throws Exception {
		mockMvc.perform(get(URL))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.message").value("Hola, Mundo!"));
	}

	@Test
	@DisplayName("GET con parametro name saluda a ese nombre")
	void saludaAlNombreRecibido() throws Exception {
		mockMvc.perform(get(URL).param("name", "Alexis"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Hola, Alexis!"));
	}

	@Test
	@DisplayName("La respuesta incluye un timestamp con formato de fecha y hora ISO")
	void incluyeTimestamp() throws Exception {
		mockMvc.perform(get(URL))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.timestamp")
						.value(matchesPattern("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}(\\.\\d+)?")));
	}

	@Test
	@DisplayName("POST no esta permitido en la ruta")
	void postNoPermitido() throws Exception {
		mockMvc.perform(post(URL))
				.andExpect(status().isMethodNotAllowed());
	}

	@Test
	@DisplayName("Una ruta inexistente devuelve 404")
	void rutaInexistente() throws Exception {
		mockMvc.perform(get("/api/v1/no-existe"))
				.andExpect(status().isNotFound());
	}

}
