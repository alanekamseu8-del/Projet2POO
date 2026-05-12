/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gsm;

/**
 * Classe Smartphone qui hérite de la classe MS.
 * Illustre les concepts d'Héritage, de Polymorphisme et d'Interface.
 * @author ALANE WILFRID
 */
public class Smartphone extends MS implements Transmetteur {
    private String os; // Exemple: Android, iOS
    private boolean compatible4G;

    // Constructeur
    public Smartphone(String nom, String prenom, String mdp, String msisdn, String imsi, String os, boolean compatible4G) {
        // "super" appelle le constructeur de la classe parente (MS)
        super(nom, prenom, mdp, msisdn, imsi);
        this.os = os;
        this.compatible4G = compatible4G;
    }

    // --- Implémentation des méthodes de l'interface Transmetteur ---

    @Override
    public void emettreDonnees(double tailleMo) {
        System.out.println("[Liaison Montante] " + getPrenom() + " envoie " + tailleMo + " Mo vers la BTS.");
    }

    @Override
    public void recevoirTrafic(double tailleMo) {
        System.out.println("[Liaison Descendante] Le smartphone de " + getPrenom() + " reçoit " + tailleMo + " Mo.");
    }

    // --- Redéfinition de la méthode d'affichage (Polymorphisme) ---

    @Override
    public void afficherCaracteristiques() {
        // On affiche d'abord les infos de base du MS
        super.afficherCaracteristiques(); 
        // On ajoute les spécificités du Smartphone
        System.out.println("Appareil      : Smartphone");
        System.out.println("Système OS    : " + os);
        System.out.println("Compatible 4G : " + (compatible4G ? "Oui" : "Non"));
        System.out.println("======================================");
    }

    // Méthode spécifique au Smartphone
    public void installerApplication(String nomApp) {
        System.out.println("Installation de " + nomApp + " en cours sur le smartphone de " + getPrenom() + "...");
    }
}
