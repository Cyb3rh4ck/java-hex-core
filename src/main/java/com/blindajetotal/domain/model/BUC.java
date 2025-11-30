package com.blindajetotal.domain.model;

import java.util.Objects;

// Java 17 Record: Inmutable, conciso y perfecto para VOs.
public record BUC(String valor) {
    
    // Compact constructor para validación
    public BUC {
        Objects.requireNonNull(valor, "El BUC no puede ser nulo.");
        // Validación de formato
        if (!valor.matches("^[A-Z]{3}\\d{8}$")) {
            throw new IllegalArgumentException("Formato de BUC inválido: " + valor);
        }
    }
}
