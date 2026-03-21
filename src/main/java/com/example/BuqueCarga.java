package com.example;

public class BuqueCarga extends Transporte {

    // Atributo propio
    private int cantidadContenedores;

    // Constructor
    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    // Método propio: atracar en puerto
    public void atracarEnPuerto() {
        System.out.println("El buque " + getIdTransporte() + " está listo para descarga en el puerto.");
    }

    // Método mostrarDatos: muestra la información básica
    public void mostrarDatos() {
        System.out.println("--- Buque de Carga ---");
        System.out.println("ID: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad de carga: " + getCapacidadCarga());
        System.out.println("Contenedores: " + cantidadContenedores);
    }
}
