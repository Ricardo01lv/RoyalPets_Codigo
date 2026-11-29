package com.mycompany.royalpets.domain.enumeration;

/**
 * The EstadoAgenda enumeration.
 */
public enum EstadoAgenda {
    PROGRAMADA("Programada"),
    ATENDIDA("Atendida"),
    CANCELADA("Cancelada");

    private final String value;

    EstadoAgenda(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
