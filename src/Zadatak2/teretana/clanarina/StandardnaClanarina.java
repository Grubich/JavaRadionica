package Zadatak2.teretana.clanarina;

public class StandardnaClanarina extends Clanarina {

    @Override
    public void setClan(String clan) {
        if (clan == null || clan.length() < 3)
            throw new RuntimeException("Clan mora imati bar 3 znaka");
        this.clan = clan;
    }

    @Override
    public String getTip() {
        return "standardna";
    }

    @Override
    public double izracunajCenu() {
        double cena = 3500 * brojMeseci;
        if (brojMeseci >= 6)
            cena = cena * 0.9; // 10% popusta
        return cena;
    }
}
