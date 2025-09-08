package org.java;

public class VoitureElectrique extends Voiture implements Electrique{

    private int autonomie; // en kilomètres
    private int capaciteBatterie; // en kWh
    private int niveauBatterie; // en kWh

    public VoitureElectrique(final String marque, final String modele, final int annee, final String couleur, final int capaciteBatterie) throws Exception {
        super(marque, modele, annee, couleur);
        if (capaciteBatterie <= 0) {
            throw new Exception("La capacité de la batterie doit être un nombre positif.");
        }
        this.capaciteBatterie = capaciteBatterie;
        this.niveauBatterie = capaciteBatterie; // Batterie pleine au départ
        this.autonomie = capaciteBatterie * 5; // J'ai supposé que chaque kWh donne 5 km d'autonomie
    }

    public int getAutonomie() {
        return autonomie;
    }

    public int getCapaciteBatterie() {
        return capaciteBatterie;
    }

    public int getNiveauBatterie() {
        return niveauBatterie;
    }


    public void recharger(final int size) {
        this.niveauBatterie = this.capaciteBatterie;
        System.out.println("La batterie est maintenant complètement rechargée.");
    }

    @Override
    public void recharger() {

    }
}
