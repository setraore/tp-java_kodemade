package org.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GarageTest {

    @Test
    @DisplayName("Test du constructeur de la classe Garage")
    void TestOfAfficherVehicules() {
        Vehicule vehicule = new Vehicule("Peugeot", "208", 2020, "Essence");
        assertEquals("Peugeot", vehicule.getMarque());
        assertEquals("208", vehicule.getModele());
        assertEquals(2020, vehicule.getAnnee());
        assertEquals("Essence", vehicule.getCouleur());
    }

    @Test
    void TestOfVoitureClass() throws Exception {
        Voiture voiture = new Voiture("Lambo", "urus", 2024, "Essence");
        assertEquals("Lambo", voiture.getMarque());
        assertEquals("urus", voiture.getModele());
        assertEquals(2024, voiture.getAnnee());
        assertEquals("Essence", voiture.getCouleur());
    }

    @Test
    void TestOfMotoClass() {
        Moto moto = new Moto("Yamaha", "R1", 2021, "Bleu");
        assertEquals("Yamaha", moto.getMarque());
        assertEquals("R1", moto.getModele());
        assertEquals(2021, moto.getAnnee());
        assertEquals("Bleu", moto.getCouleur());
    }

    @Test
    void TestOfAfficherDetailsMoto() {
        Moto moto = new Moto("Yamaha", "R1", 2021, "Bleu");
        moto.afficherDetails();
    }

    @Test
    @DisplayName("Test de la classe voiture electrique")
    void TestOfVoitureElectrique() throws Exception {
        VoitureElectrique voitureElectrique = new VoitureElectrique("Tesla", "Model S", 2022, "Noir", 100);
        assertEquals("Tesla", voitureElectrique.getMarque());
        assertEquals("Model S", voitureElectrique.getModele());
        assertEquals(2022, voitureElectrique.getAnnee());
        assertEquals("Noir", voitureElectrique.getCouleur());
        assertEquals(500, voitureElectrique.getAutonomie());
    }

    @Test
    @DisplayName("Test de la methode recharger")
    void TestOfRecharger() throws Exception {
        VoitureElectrique voitureElectrique = new VoitureElectrique("Tesla", "Model S", 2022, "Noir", 50);
        voitureElectrique.recharger(50);
        assertEquals(50, voitureElectrique.getNiveauBatterie(), "La batterie doit être complètement rechargée.");
    }
}