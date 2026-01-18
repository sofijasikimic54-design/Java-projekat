/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package domen;

/**
 *
 * @author Sofia
 */
public enum TipOpreme {
    
    SKIJASKE_KACIGE("Skijaske kacige"),
    SKIJASKE_NAOCARE("Skijaske naocare"),
    SKIJE("Skije"),
    SKIJASKI_STAPOVI("Skijaski stapovi"),
    PANCERICE("Pancerice"),
    VEZOVI_ZA_SKIJE("Vezovi za skije"),
    ODRZAVANJE_I_POPRAVKA_SKIJA("Odrzavanje i popravka skija");

    private final String prikaz;

    TipOpreme(String prikaz) {
        this.prikaz = prikaz;
    }

    public String getPrikaz() {
        return prikaz;
    }

    @Override
    public String toString() {
        return prikaz; // Ako ga prikažeš npr. u JComboBox-u, videće se lepo ime
    }
}
