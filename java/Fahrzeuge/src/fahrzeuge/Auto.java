/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fahrzeuge;

/**
 *
 * @author PalygaEdw27
 */

public class Auto {
    private String farbe;
private boolean istAn;
// Konstruktor
public Auto(String lack) {
farbe = lack;
istAn = false;
}
// ¨ubrige Methoden
public void starteMotor() {
istAn = true;
}
public void motorAus() {
istAn = false;
}
public String gibFarbe() {
return farbe;
}
}
    

