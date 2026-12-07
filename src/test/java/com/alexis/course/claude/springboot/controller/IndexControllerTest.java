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

	private static final String URL_USER = "/api/v1/user";

	private static final String URL_USER_DTO = "/api/v1/user-dto";

	private static final String URL_USER_RESPONSE = "/api/v1/user-response";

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

	@Test
	@DisplayName("GET /user devuelve message, timestamp y los datos del usuario anidados en 'user'")
	void handlerDevuelveDatosDelUsuario() throws Exception {
		mockMvc.perform(get(URL_USER)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.message").value("Datos del usuario obtenidos correctamente"))
				.andExpect(jsonPath("$.timestamp").exists())
				.andExpect(jsonPath("$.user.nombre").value("Alexis"))
				.andExpect(jsonPath("$.user.apellido").value("Jauregui"))
				.andExpect(jsonPath("$.user.email").value("alexis@example.com"));
	}

	@Test
	@DisplayName("GET /user no deja los datos del usuario en el nivel superior del JSON")
	void handlerNoDejaDatosDelUsuarioEnElNivelSuperior() throws Exception {
		mockMvc.perform(get(URL_USER)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.nombre").doesNotExist())
				.andExpect(jsonPath("$.apellido").doesNotExist())
				.andExpect(jsonPath("$.email").doesNotExist());
	}

	@Test
	@DisplayName("GET /user sin un parametro obligatorio devuelve 400")
	void handlerSinParametroObligatorio() throws Exception {
		mockMvc.perform(get(URL_USER)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@DisplayName("GET /user solo produce JSON: si el cliente pide XML responde 406")
	void handlerSoloProduceJson() throws Exception {
		mockMvc.perform(get(URL_USER)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com")
						.accept(MediaType.APPLICATION_XML))
				.andExpect(status().isNotAcceptable());
	}

	@Test
	@DisplayName("GET /hello devuelve los campos en orden: message, timestamp")
	void helloRespetaElOrdenDeLosCampos() throws Exception {
		mockMvc.perform(get(URL))
				.andExpect(status().isOk())
				.andExpect(content().string(matchesPattern(
						"^\\{\"message\":.*,\"timestamp\":.*}$")));
	}

	@Test
	@DisplayName("GET /user devuelve los campos en orden: message, timestamp, user{nombre, apellido, email}")
	void userRespetaElOrdenDeLosCampos() throws Exception {
		mockMvc.perform(get(URL_USER)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().string(matchesPattern(
						"^\\{\"message\":.*,\"timestamp\":.*,"
								+ "\"user\":\\{\"nombre\":.*,\"apellido\":.*,\"email\":.*}}$")));
	}

	@Test
	@DisplayName("GET /user-dto devuelve message, timestamp y el UserDTO anidado en 'user'")
	void userDtoDevuelveDatosDelUsuario() throws Exception {
		mockMvc.perform(get(URL_USER_DTO)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.message").value("Datos del usuario obtenidos correctamente"))
				.andExpect(jsonPath("$.timestamp").exists())
				.andExpect(jsonPath("$.user.nombre").value("Alexis"))
				.andExpect(jsonPath("$.user.apellido").value("Jauregui"))
				.andExpect(jsonPath("$.user.email").value("alexis@example.com"));
	}

	@Test
	@DisplayName("GET /user-dto no deja los datos del usuario en el nivel superior del JSON")
	void userDtoNoDejaDatosDelUsuarioEnElNivelSuperior() throws Exception {
		mockMvc.perform(get(URL_USER_DTO)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.nombre").doesNotExist())
				.andExpect(jsonPath("$.apellido").doesNotExist())
				.andExpect(jsonPath("$.email").doesNotExist());
	}

	@Test
	@DisplayName("GET /user-dto devuelve los campos en orden: message, timestamp, user{nombre, apellido, email}")
	void userDtoRespetaElOrdenDeLosCampos() throws Exception {
		mockMvc.perform(get(URL_USER_DTO)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().string(matchesPattern(
						"^\\{\"message\":.*,\"timestamp\":.*,"
								+ "\"user\":\\{\"nombre\":.*,\"apellido\":.*,\"email\":.*}}$")));
	}

	@Test
	@DisplayName("GET /user-dto sin un parametro obligatorio devuelve 400")
	void userDtoSinParametroObligatorio() throws Exception {
		mockMvc.perform(get(URL_USER_DTO)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@DisplayName("GET /user-dto solo produce JSON: si el cliente pide XML responde 406")
	void userDtoSoloProduceJson() throws Exception {
		mockMvc.perform(get(URL_USER_DTO)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com")
						.accept(MediaType.APPLICATION_XML))
				.andExpect(status().isNotAcceptable());
	}

	@Test
	@DisplayName("GET /user-response devuelve 200, JSON, message, timestamp y el UserDTO en 'user'")
	void userResponseDevuelveDatosDelUsuario() throws Exception {
		mockMvc.perform(get(URL_USER_RESPONSE)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.message").value("Datos del usuario obtenidos correctamente"))
				.andExpect(jsonPath("$.timestamp").exists())
				.andExpect(jsonPath("$.user.nombre").value("Alexis"))
				.andExpect(jsonPath("$.user.apellido").value("Jauregui"))
				.andExpect(jsonPath("$.user.email").value("alexis@example.com"));
	}

	@Test
	@DisplayName("GET /user-response devuelve los campos en orden: message, timestamp, user{nombre, apellido, email}")
	void userResponseRespetaElOrdenDeLosCampos() throws Exception {
		mockMvc.perform(get(URL_USER_RESPONSE)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui")
						.param("email", "alexis@example.com"))
				.andExpect(status().isOk())
				.andExpect(content().string(matchesPattern(
						"^\\{\"message\":.*,\"timestamp\":.*,"
								+ "\"user\":\\{\"nombre\":.*,\"apellido\":.*,\"email\":.*}}$")));
	}

	@Test
	@DisplayName("GET /user-response sin un parametro obligatorio devuelve 400")
	void userResponseSinParametroObligatorio() throws Exception {
		mockMvc.perform(get(URL_USER_RESPONSE)
						.param("nombre", "Alexis")
						.param("apellido", "Jauregui"))
				.andExpect(status().isBadRequest());
	}

}
