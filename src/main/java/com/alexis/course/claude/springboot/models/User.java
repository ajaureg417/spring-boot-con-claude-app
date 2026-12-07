package com.alexis.course.claude.springboot.models;

/**
 * Datos del usuario. Al ser un record, Jackson lo serializa con los campos
 * en el orden en que estan declarados: nombre, apellido, email.
 */
public record User(String nombre, String apellido, String email) {
}
