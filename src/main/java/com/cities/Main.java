package com.cities;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numAvions = 0;
        while (numAvions < 10) {
            System.out.print("Nombre total d'avions (mínim 10): ");
            if (sc.hasNextInt()) {
                numAvions = sc.nextInt();
                if (numAvions < 10) {
                    System.out.println("ERROR: Han de ser com a mínim 10 avions.");
                }
            } else {
                System.out.println("Introdueix un número vàlid.");
                sc.next();
            }
        }

        int numPistes = 0;
        while (numPistes < 2) {
            System.out.print("Nombre de pistes (mínim 2): ");
            if (sc.hasNextInt()) {
                numPistes = sc.nextInt();
                if (numPistes < 2) {
                    System.out.println("ERROR: Mínim 2 pistes.");
                }
            } else {
                System.out.println("Introdueix un número vàlid.");
                sc.next();
            }
        }

        System.out.println("\nSimulació iniciada. Escriu 'fi' i Enter per acabar.");

        TorreControl torre = new TorreControl(numPistes);
        List<Avio> avions = new ArrayList<>();

        for (int i = 1; i <= numAvions; i++) {
            Avio a = new Avio("AV" + String.format("%03d", i), torre);
            avions.add(a);
            a.start();
        }

        Thread monitor = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                torre.imprimirEstat(avions);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        monitor.start();

        while (true) {
            String txt = sc.next();
            if (txt.equalsIgnoreCase("fi")) {
                break;
            }
        }

        // Aturar avions
        for (Avio a : avions) {
            a.detener();
        }

        monitor.interrupt();

        System.out.println("\nSimulació finalitzada.");
    }
}