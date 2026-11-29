package com.mycompany.royalpets.domain.enumeration;

/**
 * The Genero enumeration.
 */
public enum Genero {
    MACHO("Macho"),
    HEMBRA("Hembra");

    private final String value;

    Genero(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
