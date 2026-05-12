/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gsm;

/**
 * Classe de test finale pour le projet GSM.
 * @author ALANE WILFRID
 */
public class TestReseau {
    public static void main(String[] args) {
        
        // 1. Création du Réseau (Nom, Up, Down, Accès, DébitUp, DébitDown, Délai)
        Reseau monReseau = new Reseau("MTN-Cameroon", "900MHz", "1800MHz", "FDMA/TDMA", 75.0, 150.0, 15);

        // 2. Création d'une BTS avec une petite capacité pour tester l'exception
        // (ID, Lieu, Hauteur, Milieu, Rayon, Puissance, MaxUtilisateurs = 2)
        BTS btsDschang = new BTS(101, "Campus UDs", 40.0, "Urbain", 2.5, 50.0, 2);
        monReseau.ajouterBTS(btsDschang);

        // 3. Création d'un Smartphone (Héritage)
        Smartphone s1 = new Smartphone("Wilfrid", "Alane", "mdp123", "670001122", "IMSI-001", "Android", true);
        Smartphone s2 = new Smartphone("Dupont", "Jean", "pass", "699887766", "IMSI-002", "iOS", true);
        Smartphone s3 = new Smartphone("Test", "User", "test", "655000000", "IMSI-003", "Android", false);

        System.out.println("\n--- Phase de Connexion des Mobiles ---");
        
        // 4. Utilisation du bloc try-catch pour gérer l'Exception de saturation
        try {
            btsDschang.ajouterMS(s1);
            btsDschang.ajouterMS(s2);
            
            // Cette ligne va déclencher l'Exception car la capacité est de 2
            System.out.println("Tentative d'ajout d'un 3ème mobile...");
            btsDschang.ajouterMS(s3); 
            
        } catch (CelluleSatureeException e) {
            System.err.println("ERREUR CAPTUREE : " + e.getMessage());
        }

        // 5. Test de la Transmission (Interface Transmetteur)
        System.out.println("\n--- Simulation de Trafic Radio ---");
        s1.emettreDonnees(15.5); // Liaison montante
        s1.recevoirTrafic(42.0); // Liaison descendante

        // 6. Test du Polymorphisme et Infos
        System.out.println("\n--- Profils et Localisation ---");
        s1.afficherCaracteristiques();
        
        // Rechercher où se trouve l'utilisateur sur le réseau
        monReseau.rechercherLocalisationUtilisateur("670001122");

        // 7. Performances globales
        monReseau.afficherPerformances();
        System.out.println("\nNombre total d'abonnés sur le réseau : " + monReseau.calculerNombreBTS("tout"));
        
        System.out.println("\nSimulation terminée avec succès !");
    }
} 

