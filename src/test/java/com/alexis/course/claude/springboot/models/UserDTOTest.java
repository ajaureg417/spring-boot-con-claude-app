package com.alexis.course.claude.springboot.models;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de {@link UserDTO}.
 */
class UserDTOTest {

	@Test
	@DisplayName("El constructor asigna nombre, apellido y email")
	void constructorAsignaLosAtributos() {
		UserDTO user = new UserDTO("Alexis", "Jauregui", "alexis@example.com");

		assertThat(user.nombre()).isEqualTo("Alexis");
		assertThat(user.apellido()).isEqualTo("Jauregui");
		assertThat(user.email()).isEqualTo("alexis@example.com");
	}

	@Test
	@DisplayName("Es inmutable: es un record, sus campos son final y no tiene setters")
	void esInmutable() {
		assertThat(UserDTO.class.isRecord()).isTrue();

		for (Field field : UserDTO.class.getDeclaredFields()) {
			assertThat(Modifier.isFinal(field.getModifiers()))
					.as("el campo %s debe ser final", field.getName())
					.isTrue();
		}

		assertThat(Arrays.stream(UserDTO.class.getMethods()).map(Method::getName))
				.noneMatch(name -> name.startsWith("set"));
	}

	@Test
	@DisplayName("Dos DTO con los mismos datos son iguales y tienen el mismo hashCode")
	void equalsYHashCode() {
		UserDTO a = new UserDTO("Alexis", "Jauregui", "alexis@example.com");
		UserDTO b = new UserDTO("Alexis", "Jauregui", "alexis@example.com");
		UserDTO c = new UserDTO("Ana", "Perez", "ana@example.com");

		assertThat(a).isEqualTo(b).hasSameHashCodeAs(b);
		assertThat(a).isNotEqualTo(c);
	}

	@Test
	@DisplayName("toString devuelve un JSON con los tres atributos en orden")
	void toStringDevuelveJson() {
		UserDTO user = new UserDTO("Alexis", "Jauregui", "alexis@example.com");

		assertThat(user.toString())
				.isEqualTo("{\"nombre\":\"Alexis\",\"apellido\":\"Jauregui\",\"email\":\"alexis@example.com\"}");
	}

	@Test
	@DisplayName("toString escapa las comillas para que el JSON siga siendo valido")
	void toStringEscapaCaracteresEspeciales() {
		UserDTO user = new UserDTO("Juan \"Pepe\"", "O'Neil", "juan@example.com");

		assertThat(user.toString())
				.isEqualTo("{\"nombre\":\"Juan \\\"Pepe\\\"\",\"apellido\":\"O'Neil\",\"email\":\"juan@example.com\"}");
	}

	@Test
	@DisplayName("toString con valores nulos los escribe como null")
	void toStringConNulos() {
		UserDTO user = new UserDTO("Alexis", null, null);

		assertThat(user.toString())
				.isEqualTo("{\"nombre\":\"Alexis\",\"apellido\":null,\"email\":null}");
	}

}
