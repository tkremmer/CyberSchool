package src.Model;

public class SpielAufgabe {
    private String beschreibung;
    private boolean geloest;
    private String loesung;
    private String tipp;
    private boolean tippGenutzt;

    public SpielAufgabe(String beschreibung, boolean geloest, String loesung, String tipp, boolean tippgenutzt) {
        this.beschreibung = beschreibung; 
        this.geloest = geloest;
        this.loesung = loesung;
        this.tipp = tipp;
        this.tippGenutzt = tippgenutzt;
    }

    public int berechnePunkte() {
        if(this.getGeloest() == true) {
            if(this.getTippGenutzt() == true) {
                return 50;
            }
            return 100;
        }
        else {
            throw new RuntimeException("Frage wurde nicht gelöst");
        }

    }
    public boolean pruefeLoesung(String antwort) {
        if(antwort.trim().toLowerCase().equals(this.loesung) || antwort == loesung ) {
            return true;
        }
        else {
            return false;
        }
    }   
    public String getBeschreibung() {
        return this.beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }


    public boolean getGeloest() {
        return this.geloest;
    }

    public void setGeloest(boolean geloest) {
        this.geloest = geloest;
    }

    public String getLoesung() {
        return this.loesung;
    }

    public void setLoesung(String loesung) {
        this.loesung = loesung;
    }

    public String getTipp() {
        return this.tipp;
    }

    public void setTipp(String tipp) {
        this.tipp = tipp;
    }

    public boolean getTippGenutzt() {
        return this.tippGenutzt;
    }

    public void setTippGenutzt(boolean tippGenutzt) {
        this.tippGenutzt = tippGenutzt;
    }
}