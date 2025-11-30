package com.blindajetotal.application.dto;

public record ResultadoClienteDTO(
    String buc,
    String nombre,
    boolean estaEnListaNegra,
    boolean puedeVenderSeguro
) {}
