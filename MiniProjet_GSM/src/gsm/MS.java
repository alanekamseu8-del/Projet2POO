/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gsm;

/**
 *
 * @author ALANE WILFRID
 */
import java.util.ArrayList;
public class MS {
/**
 * Classe représentant la Mobile Station (MS)
 * Gère les informations de l'utilisateur et les appels reçus.
 */
    // Attributs caractéristiques 
    private String nom;
    private String prenom;
    private String motDePasse;
    private String msisdn; // Numéro de téléphone
    private String imsi;   // Numéro de la carte SIM
    
    // Tableau pour recevoir des appels 
    // On utilise une ArrayList pour plus de flexibilité avec les objets String
    private ArrayList<String> historiqueAppelsRecus;

    // Constructeur 
    public MS(String nom, String prenom, String motDePasse, String msisdn, String imsi) {
        this.nom = nom;
        this.prenom = prenom;
        this.motDePasse = motDePasse;
        this.msisdn = msisdn;
        this.imsi = imsi;
        this.historiqueAppelsRecus = new ArrayList<>();
    }

    // Affiche les caractéristiques de l'utilisateur 
    public void afficherCaracteristiques() {
        System.out.println("========= PROFIL UTILISATEUR =========");
        System.out.println("Nom complet : " + prenom + " " + nom);
        System.out.println("MSISDN      : " + msisdn);
        System.out.println("IMSI        : " + imsi);
        System.out.println("======================================");
    }

    // Simule la réception d'un appel 
    public void recevoirAppel(String numeroAppelant) {
        String infoAppel = "Appel reçu de : " + numeroAppelant;
        historiqueAppelsRecus.add(infoAppel);
        System.out.println("[" + msisdn + "] " + infoAppel);
    }

    // Affiche les informations des appels reçus 
    public void afficherAppelsRecus() {
        System.out.println("--- Historique des appels pour " + msisdn + " ---");
        if (historiqueAppelsRecus.isEmpty()) {
            System.out.println("Aucun appel reçu.");
        } else {
            for (String appel : historiqueAppelsRecus) {
                System.out.println("- " + appel);
            }
        }
    }

    // Getters pour permettre aux autres classes (BTS) d'accéder aux données
    public String getMsisdn() { return msisdn; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
}   

