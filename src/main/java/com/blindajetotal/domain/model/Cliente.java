package com.blindajetotal.domain.model;

// Entidad: contiene lógica de negocio y encapsula VOs.
public class Cliente {
    private final BUC buc;
    private final String nombre;
    private final CorreoElectronico correoElectronico;
    
    // Constructor de dominio (privado o simple, sin DTOs)
    public Cliente(BUC buc, String nombre, CorreoElectronico correoElectronico) {
        this.buc = buc;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
    }
    
    // Getters
    public BUC getBuc() { return buc; }
    public String getNombre() { return nombre; }
    public CorreoElectronico getCorreoElectronico() { return correoElectronico; }

    /** Lógica de Negocio Pura */
    public boolean esVendedorPotencialAltoRiesgo() {
        return nombre.contains("Riesgoso"); // Ejemplo de validación interna
    }
}
