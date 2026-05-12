/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gsm;

import java.util.ArrayList;

/**
 * Classe représentant la Station de base (BTS).
 * Gère une cellule et la liste des terminaux (MS) qui y sont attachés.
 * * @author ALANE WILFRID
 */
public class BTS {
    // Attributs caractéristiques
    private int numero;
    private String emplacement;
    private double hauteur;
    private String typeMilieu; // Urbain ou Rural
    private double rayonCouverture;
    private double puissanceEmission;
    private int maxUtilisateurs;
    
    // Liste pour stocker les utilisateurs (MS) attachés à cette BTS
    private ArrayList<MS> listeMS;

    /**
     * Constructeur de la classe BTS.
     */
    public BTS(int numero, String emplacement, double hauteur, String typeMilieu, 
               double rayonCouverture, double puissanceEmission, int maxUtilisateurs) {
        this.numero = numero;
        this.emplacement = emplacement;
        this.hauteur = hauteur;
        this.typeMilieu = typeMilieu;
        this.rayonCouverture = rayonCouverture;
        this.puissanceEmission = puissanceEmission;
        this.maxUtilisateurs = maxUtilisateurs;
        this.listeMS = new ArrayList<>();
    }

    /**
     * Affiche toutes les informations détaillées de la BTS.
     */
    public void afficherInfos() {
        System.out.println("\n********** INFOS BTS n°" + numero + " **********");
        System.out.println("Emplacement : " + emplacement + " (" + typeMilieu + ")");
        System.out.println("Hauteur     : " + hauteur + " m");
        System.out.println("Couverture  : " + rayonCouverture + " km");
        System.out.println("Capacité    : " + listeMS.size() + " / " + maxUtilisateurs);
        System.out.println("État        : " + (verifSature() ? "SATURÉE" : "OPÉRATIONNELLE"));
        System.out.println("******************************************");
    }

    /**
     * Vérifie si la capacité maximale de la cellule est atteinte.
     */
    public boolean verifSature() {
        return listeMS.size() >= maxUtilisateurs;
    }

    /**
     * Ajoute un MS à la BTS. 
     * Lève une exception si la cellule est saturée.
     */
    public void ajouterMS(MS mobile) throws CelluleSatureeException {
        if (verifSature()) {
            throw new CelluleSatureeException(this.numero);
        }
        listeMS.add(mobile);
        System.out.println("MS " + mobile.getMsisdn() + " attaché avec succès à la BTS " + numero);
    }

    /**
     * Recherche un MS dans la liste par son numéro MSISDN.
     */
    public MS rechercherMS(String msisdn) {
        for (MS m : listeMS) {
            if (m.getMsisdn().equals(msisdn)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Supprime un MS de la liste (déconnexion).
     */
    public void supprimerMS(String msisdn) {
        MS m = rechercherMS(msisdn);
        if (m != null) {
            listeMS.remove(m);
            System.out.println("MS " + msisdn + " déconnecté de la BTS " + numero);
        } else {
            System.out.println("Erreur : MS " + msisdn + " introuvable dans cette cellule.");
        }
    }

    // Getters
    public int getNumero() { return numero; }
    public String getEmplacement() { return emplacement; }
    public int getNbAbonnes() { return listeMS.size(); }
}  

