package Zadatak2.teretana.clanarina;

public class StudentskaClanarina extends Clanarina {

    @Override
    public void setClan(String clan) {
        if (clan == null || clan.length() < 5 || !clan.contains(" "))
            throw new RuntimeException("Clan mora imati bar 5 znakova i sadrzati blanko znak");
        this.clan = clan; // dozvoljeno jer je atribut protected
    }

    @Override
    public String getTip() {
        return "studentska";
    }

    @Override
    public double izracunajCenu() {
        return 2500 * brojMeseci;
    }
}