package com.alexis.course.claude.springboot.models;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de {@link MessageDTO}.
 */
class MessageDTOTest {

	private final UserDTO user = new UserDTO("Alexis", "Jauregui", "alexis@example.com");

	@Test
	@DisplayName("El constructor asigna message, timestamp y user")
	void constructorAsignaLosAtributos() {
		MessageDTO dto = new MessageDTO("Datos del usuario", "2026-12-07T10:15:30", user);

		assertThat(dto.message()).isEqualTo("Datos del usuario");
		assertThat(dto.timestamp()).isEqualTo("2026-12-07T10:15:30");
		assertThat(dto.user()).isEqualTo(user);
	}

	@Test
	@DisplayName("Es inmutable: es un record, sus campos son final y no tiene setters")
	void esInmutable() {
		assertThat(MessageDTO.class.isRecord()).isTrue();

		for (Field field : MessageDTO.class.getDeclaredFields()) {
			assertThat(Modifier.isFinal(field.getModifiers()))
					.as("el campo %s debe ser final", field.getName())
					.isTrue();
		}

		assertThat(Arrays.stream(MessageDTO.class.getMethods()).map(Method::getName))
				.noneMatch(name -> name.startsWith("set"));
	}

	@Test
	@DisplayName("Dos DTO con los mismos datos son iguales y tienen el mismo hashCode")
	void equalsYHashCode() {
		MessageDTO a = new MessageDTO("Datos del usuario", "2026-12-07T10:15:30", user);
		MessageDTO b = new MessageDTO("Datos del usuario", "2026-12-07T10:15:30",
				new UserDTO("Alexis", "Jauregui", "alexis@example.com"));
		MessageDTO c = new MessageDTO("Otro mensaje", "2026-12-07T10:15:30", user);

		assertThat(a).isEqualTo(b).hasSameHashCodeAs(b);
		assertThat(a).isNotEqualTo(c);
	}

}
