package com.santino.appdegestion.model;
import com.santino.appdegestion.model.enums.TipoLona;
import java.time.LocalDate;

public class Lona extends Insumo{
    private int id;
    private double gramaje;
    private double alto;
    private double onzas;
    private TipoLona tipo;
    private String marca;
    private double precioUnitario;
    private int stockDisponible;
    private LocalDate fechaIngreso;
    private String ubicacionAlmacen;
    private String observaciones;
    private boolean esImportada;



    public Lona(int id, double gramaje, double alto, double onzas, TipoLona tipo, String marca,
                double precioUnitario, int stockDisponible, LocalDate fechaIngreso,
                String ubicacionAlmacen, String observaciones, boolean esImportada) {
         super(id, stockDisponible, true);
        this.id = id;
        this.gramaje = gramaje;
        this.alto = alto;
        this.onzas = onzas;
        this.tipo = tipo;
        this.marca = marca;
        this.precioUnitario = precioUnitario;
        this.stockDisponible = stockDisponible;
        this.fechaIngreso = fechaIngreso;
        this.ubicacionAlmacen = ubicacionAlmacen;
        this.observaciones = observaciones;
        this.esImportada = esImportada;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getGramaje() { return gramaje; }
    public void setGramaje(double gramaje) { this.gramaje = gramaje; }

    public double getAlto() { return alto; }
    public void setAlto(double alto) { this.alto = alto; }

    public double getOnzas() { return onzas; }
    public void setOnzas(double onzas) { this.onzas = onzas; }

    public TipoLona getTipo() { return tipo; }
    public void setTipo(TipoLona tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    @Override
    public int getStockDisponible() { return stockDisponible; }
    
    public void setStockDisponible(int stockDisponible) { this.stockDisponible = stockDisponible; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public String getUbicacionAlmacen() { return ubicacionAlmacen; }
    public void setUbicacionAlmacen(String ubicacionAlmacen) { this.ubicacionAlmacen = ubicacionAlmacen; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public boolean isEsImportada() { return esImportada; }
    public void setEsImportada(boolean esImportada) { this.esImportada = esImportada; }

    @Override
    public String toString() {
        return "Lona{" +
                "id=" + id +
                ", gramaje=" + gramaje +
                ", alto=" + alto +
                ", onzas=" + onzas +
                ", tipo=" + tipo +
                ", marca='" + marca + '\'' +
                ", precioUnitario=" + precioUnitario +
                ", stockDisponible=" + stockDisponible +
                ", fechaIngreso=" + fechaIngreso +
                ", ubicacionAlmacen='" + ubicacionAlmacen + '\'' +
                ", observaciones='" + observaciones + '\'' +
                ", esImportada=" + esImportada +
                '}';
    }
    
        
}
