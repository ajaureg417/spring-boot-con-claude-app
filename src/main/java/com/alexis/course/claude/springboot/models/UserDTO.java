package com.alexis.course.claude.springboot.models;

import tools.jackson.databind.json.JsonMapper;

/**
 * DTO inmutable con los datos del usuario que devuelve la API.
 * <p>
 * Al ser un record, Java genera el constructor, los metodos de acceso
 * ({@code nombre()}, {@code apellido()}, {@code email()}), {@code equals} y
 * {@code hashCode}, y sus campos son {@code final}: no tiene setters.
 * Jackson lo serializa con los campos en el orden en que estan declarados.
 */
public record UserDTO(String nombre, String apellido, String email) {

	private static final JsonMapper JSON = JsonMapper.builder().build();

	/**
	 * Devuelve el DTO como JSON, por ejemplo
	 * {@code {"nombre":"Alexis","apellido":"Jauregui","email":"alexis@example.com"}}.
	 */
	@Override
	public String toString() {
		return JSON.writeValueAsString(this);
	}

}
