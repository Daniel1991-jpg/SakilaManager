package models;

import java.util.Objects;

public final class Ciudad {
    private int cityId;
    private String city;
    private Pais pais;
    private boolean activo;

    public Ciudad() {}

    public Ciudad(int cityId, String city, Pais pais) {
        this.cityId = cityId;
        this.city = city;
        this.pais = pais;
        this.activo = true;
    }

    public int getCityId() { return cityId; }
    public void setCityId(int cityId) { this.cityId = cityId; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Ciudad{id=" + cityId + ", nombre='" + city + "', pais=" + (pais != null ? pais.getCountry() : "N/A") + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ciudad ciudad = (Ciudad) o;
        return cityId == ciudad.cityId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(cityId);
    }
}
