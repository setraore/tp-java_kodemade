package org.java;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Garage garage = new Garage();

        System.out.println("Bonjour et bienvenu sur mon programme de gestion de véhicules !");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quelle type de vehicule voulez-vous créer : ?");
        String choix = scanner.nextLine();
        if (choix.equals("1")) {
            System.out.println("Vous aviez choisi d'achiffer une voiture. Voici la liste : \n");
            garage.afficherListeVehicules();
            System.out.println("Fin du Programme.\n");
        }
        else if (choix.equals("2")) {
            System.out.println("Vous aviez choisi d'acheter une moto. Veuillez entrer les informations suivantes :");
            System.out.print("Marque : ");
            String marque = scanner.nextLine();
            System.out.print("Modèle : ");
            String modele = scanner.nextLine();
            System.out.print("Année : ");
            int annee = scanner.nextInt();
            scanner.nextLine(); // Consommer la nouvelle ligne
            System.out.print("Couleur : ");
            String couleur = scanner.nextLine();

            Moto moto = new Moto(marque, modele, annee, couleur);
            System.out.println("Moto créée avec succès !");
            moto.afficherDetails();
        } else if (choix.equals("3")) {
            System.out.println("Vous aviez choisi d'acheter une voiture électrique. Veuillez entrer les informations suivantes :");
            System.out.print("Marque : ");
            String marque = scanner.nextLine();
            System.out.print("Modèle : ");
            String modele = scanner.nextLine();
            System.out.print("Année : ");
            int annee = scanner.nextInt();
            scanner.nextLine(); // Consommer la nouvelle ligne
            System.out.print("Couleur : ");
            String couleur = scanner.nextLine();
            System.out.print("Capacité de la batterie (en kWh) : ");
            int capaciteBatterie = scanner.nextInt();

            VoitureElectrique voitureElectrique = new VoitureElectrique(marque, modele, annee, couleur, capaciteBatterie);
            System.out.println("Voiture électrique créée avec succès !");
            System.out.println("Autonomie : " + voitureElectrique.getAutonomie() + " km");
            System.out.println("Capacité de la batterie : " + voitureElectrique.getCapaciteBatterie() + " kWh");
            System.out.println("Niveau actuel de la batterie : " + voitureElectrique.getNiveauBatterie() + " kWh");

        } else {
            System.out.println("Choix invalide. Veuillez relancer le programme et choisir une option valide entre 1, 2 ou 3.");
        }


    }
}