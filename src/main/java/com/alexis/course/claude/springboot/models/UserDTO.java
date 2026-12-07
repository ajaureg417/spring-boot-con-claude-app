package com.alexis.course.claude.springboot.models;

/**
 * DTO inmutable con los datos del usuario que devuelve la API.
 * <p>
 * Al ser un record, Java genera el constructor, los metodos de acceso
 * ({@code nombre()}, {@code apellido()}, {@code email()}), {@code equals},
 * {@code hashCode} y {@code toString}, y sus campos son {@code final}: no tiene setters.
 * Jackson lo serializa con los campos en el orden en que estan declarados.
 */
public record UserDTO(String nombre, String apellido, String email) {
}
