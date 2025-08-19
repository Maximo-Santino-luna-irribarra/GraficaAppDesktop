/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.santino.appdegestion.model;


import com.santino.appdegestion.model.enums.TipoTinta;
public class Tinta  extends Insumo {
    private int id;
    private TipoTinta tipo;
    private String color;
    private int cantidadTarros;
    private boolean estaAbierto;
    private String marca;
    private double precioPorTarro;
    private String observaciones;

    public Tinta(int id, TipoTinta tipo, String color, int cantidadTarros,
                 boolean estaAbierto, String marca, double precioPorTarro,
                 String observaciones, int stockDisponible) {
        super(id, stockDisponible, true);
        this.id = id;
        this.tipo = tipo;
        this.color = color;
        this.cantidadTarros = cantidadTarros;
        this.estaAbierto = estaAbierto;
        this.marca = marca;
        this.precioPorTarro = precioPorTarro;
        this.observaciones = observaciones;
    }

    // Getters y Setters (los puedo generar si querés)

    @Override
    public String toString() {
        return "Tinta{" +
                "id=" + id +
                ", tipo=" + tipo +
                ", color='" + color + '\'' +
                ", cantidadTarros=" + cantidadTarros +
                ", estaAbierto=" + estaAbierto +
                ", marca='" + marca + '\'' +
                ", precioPorTarro=" + precioPorTarro +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
