package org.java;

public class Moto extends Vehicule{

    public Moto(final String marque, final String modele, final int annee, final String couleur) {
        super(marque,modele,annee,couleur);
        this.marque=marque;
        this.modele=modele;
        this.annee=annee;
        this.couleur=couleur;
    }

    public void afficherDetails() {
        System.out.println("Détails de la moto :");
        System.out.println("Marque : " + getMarque());
        System.out.println("Modèle : " + getModele());
        System.out.println("Année : " + getAnnee());
        System.out.println("Couleur : " + getCouleur());
    }
}
