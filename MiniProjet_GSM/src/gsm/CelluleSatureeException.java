/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gsm;

/**
 *
 * @author ALANE WILFRID
 */

/**
 * Exception personnalisée pour gérer la saturation d'une BTS.
 */
public class CelluleSatureeException extends Exception {
    public CelluleSatureeException(int numeroBTS) {
        // Appelle le constructeur de Exception avec un message personnalisé
        super("Erreur : La BTS n°" + numeroBTS + " a atteint sa capacité maximale !");
    }
}    
