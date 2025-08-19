/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.santino.appdegestion.model;


public abstract class Insumo {
    protected int id;
    protected int stockDisponible;
    protected boolean estaAbierto;

    public Insumo(int id, int stockDisponible, boolean estaAbierto) {
        this.id = id;
        this.stockDisponible = stockDisponible;
        this.estaAbierto = estaAbierto;
    }

    public int getId() {
        return id;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public boolean estaAbierto() {
        return estaAbierto;
    }

    public String getEstado() {
        return estaAbierto ? "Abierto" : "Cerrado";
    }

    public void consumirUnidad() {
        if (stockDisponible > 0) {
            stockDisponible--;
            if (stockDisponible == 0) {
                estaAbierto = false;
            }
        }
    }
}