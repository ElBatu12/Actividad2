package com.example;

public class Transporte {

    // Atributos privados
    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    // Constructor: recibe los 3 datos y los inicializa
    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        setCombustible(combustible);
        setCapacidadCarga(capacidadCarga);
    }

    // Getters
    public String getIdTransporte() {
        return idTransporte;
    }

    public double getCombustible() {
        return combustible;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    // Setter con lógica para combustible
    public void setCombustible(double nivel) {
        if (nivel < 0) {
            combustible = 0;
        } else if (nivel > 100) {
            combustible = 100;
        } else {
            combustible = nivel;
        }
    }

    // Setter con lógica para capacidadCarga
    public void setCapacidadCarga(double carga) {
        if (carga < 0) {
            System.out.println("Error: la capacidad de carga no puede ser negativa.");
        } else {
            capacidadCarga = carga;
        }
    }

    // Método viajar: resta 1 unidad de combustible por cada 10km
    public void viajar(int distancia) {
        double consumo = distancia / 10.0;
        setCombustible(getCombustible() - consumo);
        System.out.println(idTransporte + " viajó " + distancia + "km. Combustible restante: " + getCombustible());
    }
}
