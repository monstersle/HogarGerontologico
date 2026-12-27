package com.hogar.gerontologico.model;

public enum CategoriaServicio {
    INDIVIDUAL("Habitación individual"),
    COMPARTIDA("Habitación compartida"),
    DIURNA("Atención diurna");

    private final String label;

    CategoriaServicio(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
