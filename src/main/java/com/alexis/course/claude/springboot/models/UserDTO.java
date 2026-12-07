package com.alexis.course.claude.springboot.models;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * DTO con los datos del usuario que devuelve la API.
 * <p>
 * {@code @JsonPropertyOrder} fija el orden de los campos en el JSON:
 * nombre, apellido, email.
 */
@JsonPropertyOrder({"nombre", "apellido", "email"})
public class UserDTO {

	private String nombre;

	private String apellido;

	private String email;

	public UserDTO() {
	}

	public UserDTO(String nombre, String apellido, String email) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.email = email;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof UserDTO other)) {
			return false;
		}
		return Objects.equals(nombre, other.nombre)
				&& Objects.equals(apellido, other.apellido)
				&& Objects.equals(email, other.email);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre, apellido, email);
	}

	@Override
	public String toString() {
		return "UserDTO{nombre='" + nombre + "', apellido='" + apellido + "', email='" + email + "'}";
	}

}
