package mediatheque.ui;

import mediatheque.model.*;
import mediatheque.service.Mediatheque;

public class TestMediatheque{
    public Static void main (String[] args){
     Mediatheque mediatheque = new Mediatheque (10);

//  Création de livres et DVD
        Livre livre1 = new Livre("scjdjcj", "Deitel");
        Livre livre2 = new Livre("Pfo", "Guido");
        Dvd dvd1 = new Dvd("Inception", 148);
        Dvd dvd2 = new Dvd("Matrix", 136);

//  Ajout des médias à la médiathèque
        mediatheque.ajouterMedia(livre1);
        mediatheque.ajouterMedia(livre2);
        mediatheque.ajouterMedia(dvd1);
        mediatheque.ajouterMedia(dvd2);

//  Affichage du catalogue
       System.out.println("===== Catalogue initial =====");
        mediatheque.afficherCatalogue();

 // Création de quelques utilisateurs
        Utilisateur u1 = new Utilisateur("El Attar", "Amal", 20);
        Utilisateur u2 = new Utilisateur("Salma", "karem", 25);

//  Emprunter un livre et un DVD
        try {
            System.out.println("\n===== Emprunt des médias =====");
            livre1.emprunter(u1);
            dvd1.emprunter(u2);

            System.out.println("Livre1 emprunté ? " + livre1.estEmprunte());
            System.out.println("DVD1 emprunté ? " + dvd1.estEmprunte());

        } catch (Exception e) {
            System.out.println("Erreur lors de l'emprunt : " + e.getMessage());
        }

//  Tenter d'emprunter un média déjà emprunté
        try {
            System.out.println("\n===== Tentative d'emprunt d'un média déjà emprunté =====");
            livre1.emprunter(u2); // devrait lancer une exception
        } catch (Exception e) {
            System.out.println("Exception attrapée : " + e.getMessage());
        }

//  Retourner les médias
        System.out.println("\n===== Retour des médias =====");
        try {
            livre1.retourner();
            dvd1.retourner();

            System.out.println("Livre1 emprunté ? " + livre1.estEmprunte());
            System.out.println("DVD1 emprunté ? " + dvd1.estEmprunte());

        } catch (Exception e) {
            System.out.println("Erreur lors du retour : " + e.getMessage());
        }

//  Réafficher le catalogue pour voir l'état
        System.out.println("\n===== Catalogue final =====");
        mediatheque.afficherCatalogue();
    }
    Affichable[] elements= new Affichable[4];
    elements[0]=livre1;
    elements[1]=livre2;     
    elements[2]=dvd1;
    elements[3]=dvd2;
    Afficheur.afficherTout(elements);
}
    