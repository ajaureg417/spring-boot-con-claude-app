package com.alexis.course.claude.springboot.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.alexis.course.claude.springboot.models.MessageDTO;
import com.alexis.course.claude.springboot.models.UserDTO;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

/**
 * Pruebas unitarias de {@link IndexController}: llaman a los metodos directamente,
 * sin Spring ni HTTP, para verificar los tipos y la inmutabilidad de lo que devuelven.
 */
class IndexControllerUnitTest {

	private final IndexController controller = new IndexController();

	@Test
	@DisplayName("hello devuelve las claves en orden: message, timestamp")
	void helloDevuelveLasClavesEnOrden() {
		Map<String, Object> body = controller.hello("Alexis");

		assertThat(body).containsOnlyKeys("message", "timestamp");
		assertThat(body.keySet()).containsExactly("message", "timestamp");
		assertThat(body.get("message")).isEqualTo("Hola, Alexis!");
	}

	@Test
	@DisplayName("handler devuelve las claves en orden: message, timestamp, user")
	void handlerDevuelveLasClavesEnOrden() {
		Map<String, Object> body = controller.handler("Alexis", "Jauregui", "alexis@example.com");

		assertThat(body.keySet()).containsExactly("message", "timestamp", "user");
		assertThat(body.get("message")).isEqualTo("Datos del usuario obtenidos correctamente");
	}

	@Test
	@DisplayName("handler devuelve 'user' como un Map ordenado con nombre, apellido y email")
	void handlerDevuelveUserComoMapOrdenado() {
		Map<String, Object> body = controller.handler("Alexis", "Jauregui", "alexis@example.com");

		assertThat(body.get("user")).isInstanceOf(Map.class);
		@SuppressWarnings("unchecked")
		Map<String, Object> user = (Map<String, Object>) body.get("user");
		assertThat(user.keySet()).containsExactly("nombre", "apellido", "email");
		assertThat(user)
				.containsEntry("nombre", "Alexis")
				.containsEntry("apellido", "Jauregui")
				.containsEntry("email", "alexis@example.com");
	}

	@Test
	@DisplayName("handler devuelve 'user' inmutable: no se puede agregar, cambiar ni borrar")
	void handlerDevuelveUserInmutable() {
		Map<String, Object> body = controller.handler("Alexis", "Jauregui", "alexis@example.com");
		@SuppressWarnings("unchecked")
		Map<String, Object> user = (Map<String, Object>) body.get("user");

		assertThatThrownBy(() -> user.put("telefono", "123"))
				.isInstanceOf(UnsupportedOperationException.class);
		assertThatThrownBy(() -> user.put("nombre", "Otro"))
				.isInstanceOf(UnsupportedOperationException.class);
		assertThatThrownBy(() -> user.remove("email"))
				.isInstanceOf(UnsupportedOperationException.class);
		assertThatThrownBy(user::clear)
				.isInstanceOf(UnsupportedOperationException.class);
	}

	@Test
	@DisplayName("handlerDto devuelve un MessageDTO con el mensaje, el timestamp y el UserDTO")
	void handlerDtoDevuelveMessageDto() {
		MessageDTO dto = controller.handlerDto("Alexis", "Jauregui", "alexis@example.com");

		assertThat(dto.message()).isEqualTo("Datos del usuario obtenidos correctamente");
		assertThat(dto.timestamp()).isNotBlank();
		assertThat(dto.user()).isEqualTo(new UserDTO("Alexis", "Jauregui", "alexis@example.com"));
	}

	@Test
	@DisplayName("handlerResponseEntity devuelve un ResponseEntity con status 200, JSON y un MessageDTO")
	void handlerResponseEntityDevuelveResponseEntity() {
		ResponseEntity<MessageDTO> response =
				controller.handlerResponseEntity("Alexis", "Jauregui", "alexis@example.com");

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);

		MessageDTO body = response.getBody();
		assertThat(body).isNotNull();
		assertThat(body.message()).isEqualTo("Datos del usuario obtenidos correctamente");
		assertThat(body.timestamp()).isNotBlank();
		assertThat(body.user()).isEqualTo(new UserDTO("Alexis", "Jauregui", "alexis@example.com"));
	}

}
