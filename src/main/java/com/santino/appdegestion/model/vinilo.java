package com.santino.appdegestion.model;

import java.time.LocalDate;
import com.santino.appdegestion.model.enums.TipoVinilo;
import com.santino.appdegestion.model.enums.UsoVinilo;

public class vinilo extends Insumo {
    private String nombreComercial;
    private TipoVinilo tipo;
    private UsoVinilo uso;
    private String marca;
    private double ancho;
    private double largo;
    private double precioUnitario;
    private double precioImpreso;
    private boolean esImportado;
    private LocalDate fechaIngreso;
    private String ubicacionAlmacen;
    private String observaciones;

    public vinilo(int id, String nombreComercial, TipoVinilo tipo, UsoVinilo uso, String marca,
                  double ancho, double largo, double precioUnitario, double precioImpreso,
                  int stockDisponible, boolean esImportado, LocalDate fechaIngreso,
                  String ubicacionAlmacen, String observaciones) {
        super(id, stockDisponible, true); // 👈 Llamada al constructor de Insumo
        this.nombreComercial = nombreComercial;
        this.tipo = tipo;
        this.uso = uso;
        this.marca = marca;
        this.ancho = ancho;
        this.largo = largo;
        this.precioUnitario = precioUnitario;
        this.precioImpreso = precioImpreso;
        this.esImportado = esImportado;
        this.fechaIngreso = fechaIngreso;
        this.ubicacionAlmacen = ubicacionAlmacen;
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "Vinilo{" +
                "id=" + getId() +
                ", nombreComercial='" + nombreComercial + '\'' +
                ", tipo=" + tipo +
                ", uso=" + uso +
                ", marca='" + marca + '\'' +
                ", ancho=" + ancho +
                ", largo=" + largo +
                ", precioUnitario=" + precioUnitario +
                ", precioImpreso=" + precioImpreso +
                ", stockDisponible=" + getStockDisponible() +
                ", estado='" + getEstado() + '\'' +
                ", esImportado=" + esImportado +
                ", fechaIngreso=" + fechaIngreso +
                ", ubicacionAlmacen='" + ubicacionAlmacen + '\'' +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
