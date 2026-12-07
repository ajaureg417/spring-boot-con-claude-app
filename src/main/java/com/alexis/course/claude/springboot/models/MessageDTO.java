package com.alexis.course.claude.springboot.models;

import tools.jackson.databind.json.JsonMapper;

/**
 * DTO inmutable con la respuesta del endpoint {@code /api/v1/user-dto}.
 * <p>
 * Reemplaza al LinkedHashMap de la respuesta con sus mismos atributos:
 * {@code message}, {@code timestamp} y {@code user} (el {@link UserDTO}).
 * Jackson lo serializa con los campos en el orden en que estan declarados.
 */
public record MessageDTO(String message, String timestamp, UserDTO user) {

	private static final JsonMapper JSON = JsonMapper.builder().build();

	/**
	 * Devuelve el DTO como JSON, con el usuario anidado, por ejemplo
	 * {@code {"message":"...","timestamp":"...","user":{"nombre":"...","apellido":"...","email":"..."}}}.
	 */
	@Override
	public String toString() {
		return JSON.writeValueAsString(this);
	}

}
