package com.cities;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class TorreControl {

    private int pistesTotals;
    private int pistesOcupades = 0;

    private PriorityQueue<Avio> cuaAterrament =
            new PriorityQueue<>(Comparator.comparingInt(Avio::getCombustible));

    private PriorityQueue<Avio> cuaEnlairament =
            new PriorityQueue<>(Comparator.comparingInt(Avio::getCombustible));

    public TorreControl(int pistes) {
        this.pistesTotals = pistes;
    }

    public synchronized void solicitarAterrament(Avio a) {
        a.setEstat("ESPERANT");
        cuaAterrament.add(a);

        while (true) {
            if (!cuaAterrament.isEmpty() &&
                    cuaAterrament.peek() == a &&
                    pistesOcupades < pistesTotals) {

                pistesOcupades++;
                cuaAterrament.remove(a);
                a.setEstat("ATERRANT");
                return;
            }

            esperar();
        }
    }

    public synchronized void solicitarEnlairament(Avio a) {
        a.setEstat("ESPERANT");
        cuaEnlairament.add(a);

        while (true) {

            if (!cuaAterrament.isEmpty()) {
                esperar();
                continue;
            }

            if (!cuaEnlairament.isEmpty() &&
                    cuaEnlairament.peek() == a &&
                    pistesOcupades < pistesTotals) {

                pistesOcupades++;
                cuaEnlairament.remove(a);
                a.setEstat("ENLAIRANT_SE");
                return;
            }

            esperar();
        }
    }

    public synchronized void alliberarPista(Avio a) {
        pistesOcupades--;
        a.setEstat("EN TERMINAL");
        notifyAll();
    }

    private void esperar() {
        try {
            wait();
        } catch (InterruptedException ignored) {}
    }

    public synchronized void imprimirEstat(List<Avio> avions) {

        System.out.println("\n--- ESTAT AEROPORT ---");
        System.out.println("Pistes ocupades: " + pistesOcupades + "/" + pistesTotals);

        System.out.println("Cua aterratge (ordre):");
        for (Avio a : cuaAterrament.stream().toList()) {
            System.out.println("  " + a.getNom() + " (C:" + a.getCombustible() + ")");
        }

        System.out.println("Cua enlairament (ordre):");
        for (Avio a : cuaEnlairament.stream().toList()) {
            System.out.println("  " + a.getNom() + " (C:" + a.getCombustible() + ")");
        }

        System.out.println("\nAvions (estat i combustible):");
        for (Avio a : avions) {
            System.out.println("  [" + a.getNom() + "] " + a.getEstat() +
                    " - Combustible: " + a.getCombustible());
        }
    }
}
