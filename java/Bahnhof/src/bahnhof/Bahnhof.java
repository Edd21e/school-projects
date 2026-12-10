/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bahnhof;

/**
 *
 * @author PalygaEdw27
 */
public class Bahnhof {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Lok lok = new Lok(103);
        Waggon waggon1 = new Waggon(261, "2.Klasse");
        Waggon waggon2 = new Waggon(264, "2.Klasse");
        Waggon waggon3 = new Waggon(293, "Speisewagen");
        Waggon waggon4 = new Waggon(215, "1.Klasse");
        Zug zug = new Zug ("17:33","Koeln",lok ,waggon1,waggon2,waggon3,waggon4);
        // TODO: Die Methode ausgeben() in der Klasse Zug implementieren.
        zug.ausgeben();    
    }
    
}
