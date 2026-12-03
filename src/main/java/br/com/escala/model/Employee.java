package br.com.escala.model;

import java.util.Objects;

public final class Employee {
    private final String name;

    public Employee(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("O nome não pode estar vazio.");
        }
        this.name = name.trim();
    }

    public String name() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Employee employee)) {
            return false;
        }
        return name.equalsIgnoreCase(employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }

    @Override
    public String toString() {
        return name;
    }
}
