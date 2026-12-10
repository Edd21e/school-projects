/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bahnhof;

/**
 *
 * @author PalygaEdw27
 */
public class Zug {
    private String abfahrzeit;
    private String fahrziel;
    private Lok lok;
    private Waggon waggon1;
    private Waggon waggon2;
    private Waggon waggon3;
    private Waggon waggon4;
    public Zug (String abfahrzeit, String fahrziel, Lok lok, Waggon waggon1, Waggon waggon2, Waggon waggon3, Waggon waggon4){
        this.abfahrzeit = abfahrzeit;
        this.fahrziel = fahrziel;
        this.lok = lok;
        this.waggon1 = waggon1;
        this.waggon2 = waggon2;
        this.waggon3 = waggon3;
        this.waggon4 = waggon4;
    
    }
public String zuginfo(){
        String ergebnis = "";
        return ergebnis;
    //System.out.println(abfahrzeit + " nach " + fahrziel);
       // lok.ausgeben();
        //waggon1.ausgeben();
        //waggon2.ausgeben();
        //waggon3.ausgeben();
        //waggon4.ausgeben();
    }
}
