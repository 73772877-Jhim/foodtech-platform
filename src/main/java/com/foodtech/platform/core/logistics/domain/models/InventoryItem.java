package com.foodtech.platform.core.logistics.domain.models;

public class InventoryItem {
    private String producto;
    private String categoria;
    private double stockActual;
    private double stockMinimo;
    private String almacen;

    public InventoryItem(String producto, String categoria, double stockActual, double stockMinimo, String almacen) {
        this.producto = producto;
        this.categoria = categoria;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.almacen = almacen;
    }

    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getStockActual() { return stockActual; }
    public void setStockActual(double stockActual) { this.stockActual = stockActual; }

    public double getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(double stockMinimo) { this.stockMinimo = stockMinimo; }

    public String getAlmacen() { return almacen; }
    public void setAlmacen(String almacen) { this.almacen = almacen; }
}