package org.java;

import java.util.LinkedList;
import java.util.List;

public class Garage {

    private List<Vehicule> vehicules =new LinkedList<Vehicule>();

    public Garage() throws Exception {
        vehicules.add((new Voiture("Peugeot", "208", 2020, "Essence")));
        vehicules.add((new Voiture("Chevrolet", "Cruze", 2020, "Gasoile")));
        vehicules.add((new Voiture("Lambo", "Revuelto", 2024, "Essence")));
        vehicules.add((new Voiture("Mercedes", "Brabus", 2024, "Essence")));
    }

    public void afficherListeVehicules(){
        for (Vehicule vehicule : vehicules) {
            System.out.println(vehicule);
        }
    }

}
