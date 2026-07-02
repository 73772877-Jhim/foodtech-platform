
package com.foodtech.platform.core.production.domain.models;

public class Location {
    private String departamento;
    private String provincia;
    private String distrito;

    public Location(String departamento, String provincia, String distrito) {
        this.departamento = departamento;
        this.provincia = provincia;
        this.distrito = distrito;
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }
}