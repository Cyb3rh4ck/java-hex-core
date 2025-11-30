package com.blindajetotal.infrastructure.dto;

public record ResultadoClienteResponseDTO(
    String buc,
    String nombre,
    boolean estaEnListaNegra,
    boolean puedeVenderSeguro
) {}
