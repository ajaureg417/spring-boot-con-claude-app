package com.alexis.course.claude.springboot.models;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de {@link UserDTO}.
 */
class UserDTOTest {

	@Test
	@DisplayName("El constructor con argumentos asigna nombre, apellido y email")
	void constructorAsignaLosAtributos() {
		UserDTO user = new UserDTO("Alexis", "Jauregui", "alexis@example.com");

		assertThat(user.getNombre()).isEqualTo("Alexis");
		assertThat(user.getApellido()).isEqualTo("Jauregui");
		assertThat(user.getEmail()).isEqualTo("alexis@example.com");
	}

	@Test
	@DisplayName("Los setters modifican los atributos")
	void settersModificanLosAtributos() {
		UserDTO user = new UserDTO();
		user.setNombre("Ana");
		user.setApellido("Perez");
		user.setEmail("ana@example.com");

		assertThat(user.getNombre()).isEqualTo("Ana");
		assertThat(user.getApellido()).isEqualTo("Perez");
		assertThat(user.getEmail()).isEqualTo("ana@example.com");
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
	@DisplayName("toString incluye los tres atributos")
	void toStringIncluyeLosAtributos() {
		UserDTO user = new UserDTO("Alexis", "Jauregui", "alexis@example.com");

		assertThat(user.toString())
				.isEqualTo("UserDTO{nombre='Alexis', apellido='Jauregui', email='alexis@example.com'}");
	}

}
