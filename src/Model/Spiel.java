package src.Model;

import java.io.FileReader;
import java.io.Reader;

import com.google.gson.Gson;

public class Spiel {
    private int aktuelleAufgabe;
    private int punkteStand;
    private SpielAufgabe[] aufgaben;
    
    public Spiel() {
        //Gson gson = new Gson();
        //try(Reader reader = new FileReader("Aufgaben.json")) {  
        //  this.aufgaben = gson.fromJson(reader,SpielAufgabe[].class);
        //  }
        //}
        //catch(IOException e) {
        //System.out.println(e);
        //} 
        
    }
    public String fordereTippAn() {
        aufgaben[aktuelleAufgabe].setTippGenutzt(true);
        return aufgaben[aktuelleAufgabe].getTipp();
    }
    public boolean gibLoesungAn(String s) {
        return true;
    }
    public boolean istBeendet() {
        if(aufgaben[aufgaben.length - 1].getGeloest() == true) {
        return true;
        }
        else {
            return false;
        }
    }
    public void naechsteAufgabe() {
        
    }
    public void starten() {

    }
}
