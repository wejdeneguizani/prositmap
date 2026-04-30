package gestion;

import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {

        AffectationHashMap affectation = new AffectationHashMap();

        Employe e1 = new Employe(3, "Alice");
        Employe e2 = new Employe(1, "Bob");
        Employe e3 = new Employe(2, "Carla");

        Departement d1 = new Departement(10, "RH");
        Departement d2 = new Departement(20, "IT");
        Departement d3 = new Departement(30, "Finance");

        affectation.ajouterEmployeDepartement(e1, d1);
        affectation.ajouterEmployeDepartement(e2, d2);
        affectation.ajouterEmployeDepartement(e3, d3);

        System.out.println(" Affectations ");
        affectation.afficherEmployesEtDepartements();

        System.out.println("\n Tentative doublon ");
        affectation.ajouterEmployeDepartement(e1, d2);

        affectation.supprimerEmploye(e3);
        System.out.println("\n Après suppression de Carla ");
        affectation.afficherEmployesEtDepartements();

        affectation.supprimerEmployeEtDepartement(e2, d2);
        System.out.println("\n Après suppression Bob-IT ");
        affectation.afficherEmployesEtDepartements();

        affectation.ajouterEmployeDepartement(e2, d2);
        affectation.ajouterEmployeDepartement(e3, d3);

        System.out.println("\n Employés ");
        affectation.afficherEmployes();
        System.out.println("\nDépartements ");
        affectation.afficherDepartements();

        System.out.println("\nRecherche e1 : " + affectation.rechercherEmploye(e1));
        System.out.println("Recherche d3 : " + affectation.rechercherDepartement(d3));

        System.out.println("\n Affectations triées par ID ");
        TreeMap<Employe, Departement> triee = affectation.trierMap();
        for (Map.Entry<Employe, Departement> entry : triee.entrySet()) {
            System.out.println(entry.getKey() + " --> " + entry.getValue());
        }
    }
}