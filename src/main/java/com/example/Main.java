package com.example;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        CamionDeReparto camion = new CamionDeReparto("CAM-01", 100, 5000, true);
        BuqueCarga buque = new BuqueCarga("BUQ-01", 100, 20000, 50);

        camion.setCombustible(-20);
        System.out.println("Combustible del camión tras setCombustible(-20): " + camion.getCombustible());

        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        System.out.println("\n--- Todos viajan 100km ---");
        for (Transporte t : flota) {
            t.viajar(100);
        }

        System.out.println();
        buque.mostrarDatos();
        buque.atracarEnPuerto();
    }
}
