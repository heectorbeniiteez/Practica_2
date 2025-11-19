package com.cities;

import java.util.Random;

public class Avio extends Thread {

    private String nom;
    private TorreControl torre;
    private String estat = "EN VOL";
    private int combustible = 10 + new Random().nextInt(11); // 10–20
    private boolean actiu = true;

    public Avio(String nom, TorreControl torre) {
        this.nom = nom;
        this.torre = torre;
    }

    public String getNom() { return nom; }
    public int getCombustible() { return combustible; }
    public String getEstat() { return estat; }
    public void setEstat(String e) { estat = e; }

    public void detener() { actiu = false; interrupt(); }

    @Override
    public void run() {

        while (actiu) {

            boolean volAterrar = new Random().nextBoolean();

            if (volAterrar) {
                torre.solicitarAterrament(this);
                dormir(2000);
                torre.alliberarPista(this);
                dormir(2000); // temps en terminal
            } else {
                torre.solicitarEnlairament(this);
                dormir(2000);
                torre.alliberarPista(this);
            }

            combustible = 10 + new Random().nextInt(11);
        }
    }

    private void dormir(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {}
    }
}
