/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fahrzeuge;


/**
 *
 * @author PalygaEdw27
 */
public class Fahrzeuge {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // zwei Autos deklarieren
        fahrzeuge.Auto kaefer, ente;
        fahrzeuge.Fahrad stels,bmx,kama ;

        kaefer = new fahrzeuge.Auto("hellblau");
        ente = new fahrzeuge.Auto("rot");
        stels = new fahrzeuge.Fahrad("Stels 2007");
        bmx = new fahrzeuge.Fahrad("bmx street");
        kama = new fahrzeuge.Fahrad("Kama 2010");

        kaefer.starteMotor();

        System.out.println("Das eine Auto ist " + kaefer.gibFarbe() + ",");
        System.out.println("das andere ist " + ente.gibFarbe() + ".");
        stels.hochGang();
        System.out.println("Stels im gang " + stels.gibGang());
        stels.hochGang();
        System.out.println("Stels im gang " + stels.gibGang());
        stels.runterGang();
        System.out.println("Stels im gang " + stels.gibGang());
        kama.hochGang();
        System.out.println("Kama im gang " + bmx.gibGang());
        bmx.hochGang();
        System.out.println("Bmx im gang " +bmx.gibGang());
        
        
    }
}