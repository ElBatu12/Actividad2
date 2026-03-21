package com.example;

public class CamionDeReparto extends Transporte {

    // Atributo propio
    private boolean tieneRefrigeracion;

    // Constructor: usa super() para enviar datos al padre
    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    // Sobrescritura de viajar
    @Override
    public void viajar(int distancia) {
        if (tieneRefrigeracion) {
            // Consume el doble: 2 unidades por cada 10km
            double consumo = (distancia / 10.0) * 2;
            setCombustible(getCombustible() - consumo);
            System.out.println(getIdTransporte() + " (con refrigeración) viajó " + distancia + "km. Combustible restante: " + getCombustible());
        } else {
            // Se comporta como un transporte normal
            super.viajar(distancia);
        }
    }
}
