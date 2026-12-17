package Zadatak2.teretana.clanarina;

import java.time.LocalDate;

public abstract class Clanarina {

    // protected: vide ih podklase (StudentskaClanarina, StandardnaClanarina)
    protected String clan;
    protected LocalDate pocetak;
    protected int brojMeseci;

    public String getClan() {
        return clan;
    }

    // apstraktni setter - svaka podklasa ima svoja pravila za clana
    public abstract void setClan(String clan);

    public LocalDate getPocetak() {
        return pocetak;
    }

    public void setPocetak(LocalDate pocetak) {
        if (pocetak == null)
            throw new RuntimeException("Pocetak ne sme biti null");
        this.pocetak = pocetak;
    }

    public int getBrojMeseci() {
        return brojMeseci;
    }

    public void setBrojMeseci(int brojMeseci) {
        if (brojMeseci < 1 || brojMeseci > 12)
            throw new RuntimeException("Broj meseci mora biti od 1 do 12");
        this.brojMeseci = brojMeseci;
    }

    public abstract String getTip();

    public abstract double izracunajCenu();

    public LocalDate getKraj() {
        return pocetak.plusMonths(brojMeseci);
    }

    // toString poziva apstraktne metode - u trenutku izvrsavanja se poziva
    // verzija iz konkretne podklase (polimorfizam)
    @Override
    public String toString() {
        return "Clan: " + clan + ", tip: " + getTip() + ", od " + pocetak + " do " + getKraj()
                + ", cena: " + izracunajCenu() + " din";
    }
}
