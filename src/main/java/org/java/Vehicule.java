package org.java;

public class Vehicule {

    protected String marque;
    protected String modele;
    protected int annee;
    protected String couleur;

    public Vehicule(String marque, String modele, int annee, String couleur) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.couleur = couleur;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getAnnee() {
        return annee;
    }

    public String getCouleur() {
        return couleur;
    }

    @Override
    public String toString() {
        return "Marque : " + marque +
                ", Modèle : " + modele +
                ", Année : " + annee +
                ", Couleur : " + couleur;
    }


}
