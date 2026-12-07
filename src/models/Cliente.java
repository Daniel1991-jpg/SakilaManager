package models;

import java.util.Objects;

public final class Cliente {
    private int customerId;
    private String nombre;
    private String apellido;
    private String email;
    private Direccion direccion;
    private boolean activo;

    public Cliente() {}

    public Cliente(int customerId, String nombre, String apellido, String email, Direccion direccion) {
        this.customerId = customerId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.direccion = direccion;
        this.activo = true;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Cliente{id=" + customerId + ", nombre='" + nombre + " " + apellido + "', email='" + email + "', activo=" + activo + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return customerId == cliente.customerId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }
}
