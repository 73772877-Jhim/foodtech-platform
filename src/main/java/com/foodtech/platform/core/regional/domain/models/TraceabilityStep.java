package com.foodtech.platform.core.regional.domain.models;

public class TraceabilityStep {
    private int paso;
    private String etapa; // "Producción", "Ingreso a Almacén", "En Distribución"
    private String fechaHora;
    private String operador;
    private String detalleUbicacion;

    public TraceabilityStep(int paso, String etapa, String fechaHora, String operador, String detalleUbicacion) {
        this.paso = paso;
        this.etapa = etapa;
        this.fechaHora = fechaHora;
        this.operador = operador;
        this.detalleUbicacion = detalleUbicacion;
    }

    public int getPaso() { return paso; }
    public void setPaso(int paso) { this.paso = paso; }

    public String getEtapa() { return etapa; }
    public void setEtapa(String etapa) { this.etapa = etapa; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }

    public String getOperador() { return operador; }
    public void setOperador(String operador) { this.operador = operador; }

    public String getDetalleUbicacion() { return detalleUbicacion; }
    public void setDetalleUbicacion(String detalleUbicacion) { this.detalleUbicacion = detalleUbicacion; }
}