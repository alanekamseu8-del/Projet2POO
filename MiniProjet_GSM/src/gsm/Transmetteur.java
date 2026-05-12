/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gsm;

/**
 *
 * @author ALANE WILFRID
 */
public interface Transmetteur {
    // Méthode pour envoyer des données vers la BTS (Liaison Montante)
    void emettreDonnees(double tailleMo);
    
    // Méthode pour recevoir des données du réseau (Liaison Descendante)
    void recevoirTrafic(double tailleMo);
}  
