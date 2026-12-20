
package parkingsystem;

public class Automobil extends Vozilo {

    private int brojVrata;

    public Automobil(String registarskaOznaka, String marka,
                      int godinaProizvodnje, int brojVrata) {

        super(registarskaOznaka, marka, godinaProizvodnje);
        setBrojVrata(brojVrata);
    }

    public int getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(int brojVrata) {
        if (brojVrata < 2 || brojVrata > 5) {
            throw new IllegalArgumentException(
                "Broj vrata mora biti izmedju 2 i 5!"
            );
        }

        this.brojVrata = brojVrata;
    }

    @Override
    public String getTipVozila() {
        return "Automobil";
    }
}
