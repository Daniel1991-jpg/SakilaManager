package models;

import java.util.Objects;

public final class Pais {
    private int countryId;
    private String country;
    private boolean activo;

    public Pais() {}

    public Pais(int countryId, String country) {
        this.countryId = countryId;
        this.country = country;
        this.activo = true;
    }

    public int getCountryId() { return countryId; }
    public void setCountryId(int countryId) { this.countryId = countryId; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Pais{id=" + countryId + ", Nombre='" + country + "', activo=" + activo + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pais pais = (Pais) o;
        return countryId == pais.countryId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(countryId);
    }
}
