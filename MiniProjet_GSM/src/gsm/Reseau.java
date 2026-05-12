/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gsm;

import java.util.ArrayList;

/**
 * Classe représentant le réseau global.
 * @author ALANE WILFRID
 */
public class Reseau {
    private String nom;
    private String bandeUplink;
    private String bandeDownlink;
    private String typeAcces;
    private double debitMaxUplink;
    private double debitMaxDownlink;
    private int maxDelai;
    
    // Utilisation d'une ArrayList pour stocker les BTS
    private ArrayList<BTS> listeBTS;

    public Reseau(String nom, String bandeUplink, String bandeDownlink, String typeAcces, 
                  double debitMaxUplink, double debitMaxDownlink, int maxDelai) {
        this.nom = nom;
        this.bandeUplink = bandeUplink;
        this.bandeDownlink = bandeDownlink;
        this.typeAcces = typeAcces;
        this.debitMaxUplink = debitMaxUplink;
        this.debitMaxDownlink = debitMaxDownlink;
        this.maxDelai = maxDelai;
        this.listeBTS = new ArrayList<>();
    }

    // Ajouter une BTS au réseau 
    public void ajouterBTS(BTS bts) {
        listeBTS.add(bts);
    }

    // Calculer le nombre total d'abonnés inscrits dans tout le réseau 
    public int calculerNombreAbonnesInscrits() {
        int total = 0;
        for (BTS b : listeBTS) {
            total += b.getNbAbonnes();
        }
        return total;
    }

    // Rechercher la localisation d'un utilisateur par son numéro 
    public void rechercherLocalisationUtilisateur(String msisdn) {
        boolean trouve = false;
        for (BTS b : listeBTS) {
            MS mobile = b.rechercherMS(msisdn);
            if (mobile != null) {
                System.out.println("L'abonne " + msisdn + " est localise dans la cellule : " + b.getEmplacement());
                trouve = true;
                break;
            }
        }
        if (!trouve) System.out.println("Abonne introuvable sur le reseau.");
    }

    // Affiche les performances globales
    public void afficherPerformances() {
        System.out.println("\n===== PERFORMANCES DU RESEAU : " + nom + " =====");
        System.out.println("Acces Multiple : " + typeAcces);
        System.out.println("Bandes Frequences : Up[" + bandeUplink + "] / Down[" + bandeDownlink + "]");
        System.out.println("Debits Max : Up[" + debitMaxUplink + " Mbps] / Down[" + debitMaxDownlink + " Mbps]");
        System.out.println("Nombre de BTS actives : " + listeBTS.size());
        System.out.println("Total abonnes connectes : " + calculerNombreAbonnesInscrits());
        System.out.println("=================================================");
    }

    // CORRECTION : Remplace la méthode qui générait l'erreur UnsupportedOperationException
    public int calculerNombreBTS(String critere) {
        return listeBTS.size();
    }
}
