
package parkingsystem;

public class ParkingMesto implements Prikazivo {

    private int brojMesta;
    private boolean zauzeto;
    private Vozilo vozilo;

    public ParkingMesto(int brojMesta) {
        setBrojMesta(brojMesta);
        this.zauzeto = false;
        this.vozilo = null;
    }

    public int getBrojMesta() {
        return brojMesta;
    }

    public void setBrojMesta(int brojMesta) {
        if (brojMesta <= 0) {
            throw new IllegalArgumentException(
                "Broj parking mesta mora biti veci od 0!"
            );
        }

        this.brojMesta = brojMesta;
    }

    public boolean isZauzeto() {
        return zauzeto;
    }

    public Vozilo getVozilo() {
        return vozilo;
    }

    public void parkiraj(Vozilo vozilo) {
        if (vozilo == null) {
            throw new IllegalArgumentException(
                "Vozilo ne moze biti prazno!"
            );
        }

        if (zauzeto) {
            throw new IllegalStateException(
                "Parking mesto je vec zauzeto!"
            );
        }

        this.vozilo = vozilo;
        this.zauzeto = true;
    }

    public void oslobodiMesto() {
        this.vozilo = null;
        this.zauzeto = false;
    }

    @Override
    public String prikaziInformacije() {
        if (zauzeto) {
            return "Mesto " + brojMesta + " - ZAUZETO";
        }

        return "Mesto " + brojMesta + " - SLOBODNO";
    }
}
