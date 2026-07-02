
package com.foodtech.platform.core.production.domain.models;

import java.time.LocalDate;

public class Harvest {
    private String id;
    private String cultivo;
    private double cantidadKg;
    private LocalDate fecha;
    private String lote;
    private Location ubicacion;
    private String estado; // "Registrado", "En Distribución", "Distribuido"

    public Harvest(String id, String cultivo, double cantidadKg, LocalDate fecha, String lote, Location ubicacion, String estado) {
        this.id = id;
        this.cultivo = cultivo;
        this.cantidadKg = cantidadKg;
        this.fecha = fecha;
        this.lote = lote;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCultivo() { return cultivo; }
    public void setCultivo(String cultivo) { this.cultivo = cultivo; }

    public double getCantidadKg() { return cantidadKg; }
    public void setCantidadKg(double cantidadKg) { this.cantidadKg = cantidadKg; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }

    public Location getUbicacion() { return ubicacion; }
    public void setUbicacion(Location ubicacion) { this.ubicacion = ubicacion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}