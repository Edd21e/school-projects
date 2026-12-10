/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bahnhof;

/**
 *
 * @author PalygaEdw27
 */
public class Waggon {
    private int nummer;
    private String typ;
    public Waggon(int nummer, String typ){
    this.nummer = nummer;
    this.typ = typ;
    }
     public void ausgeben(){
        System.out.println(nummer + "-" + typ);
     }
}
