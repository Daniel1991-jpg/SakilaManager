package models;

import java.util.Objects;

public final class Direccion {
    private int addressId;
    private String address;
    private String address2;
    private String district;
    private Ciudad ciudad;
    private String postalCode;
    private String phone;
    private boolean activo;

    public Direccion() {}

    public Direccion(int addressId, String address, String district, Ciudad ciudad, String phone) {
        this.addressId = addressId;
        this.address = address;
        this.district = district;
        this.ciudad = ciudad;
        this.phone = phone;
        this.activo = true;
    }

    public int getAddressId() { return addressId; }
    public void setAddressId(int addressId) { this.addressId = addressId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public Ciudad getCiudad() { return ciudad; }
    public void setCiudad(Ciudad ciudad) { this.ciudad = ciudad; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Direccion{id=" + addressId + ", direccion='" + address + "', distrito='" + district + "', ciudad=" + (ciudad != null ? ciudad.getCity() : "N/A") + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Direccion direccion = (Direccion) o;
        return addressId == direccion.addressId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(addressId);
    }
}
