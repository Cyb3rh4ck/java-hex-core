package com.blindajetotal.domain.model;

import java.util.Objects;

public record CorreoElectronico(String email) {
    public CorreoElectronico {
        Objects.requireNonNull(email, "El CorreoElectrónico no puede ser nulo.");
        if (!email.contains("@") || email.length() < 5) {
            throw new IllegalArgumentException("Formato de email inválido.");
        }
    }
}
