/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fahrzeuge;

/**
 *
 * @author PalygaEdw27
 */
public class Fahrad {
    private String marke;
    private int gang;
    public Fahrad (String marke){
      this.marke = marke;
      gang = 1;
}
    public void hochGang(){
    if(gang < 9){
    gang++;
    }
    }
    public void runterGang(){
    if(gang>1){
    gang--;
    }
    }
    public int gibGang(){
    return gang;
}
}



