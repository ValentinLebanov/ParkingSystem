
package parkingsystem;

public abstract class Vozilo implements Prikazivo {

    // Privatni atributi
    private String registarskaOznaka;
    private String marka;
    private int godinaProizvodnje;

    // Konstruktor
    public Vozilo(String registarskaOznaka, String marka, int godinaProizvodnje) {
        setRegistarskaOznaka(registarskaOznaka);
        setMarka(marka);
        setGodinaProizvodnje(godinaProizvodnje);
    }

    // Getter i setter za registarsku oznaku
    public String getRegistarskaOznaka() {
        return registarskaOznaka;
    }

    public void setRegistarskaOznaka(String registarskaOznaka) {
        if (registarskaOznaka == null || registarskaOznaka.trim().isEmpty()) {
            throw new IllegalArgumentException("Registarska oznaka ne sme biti prazna!");
        }

        this.registarskaOznaka = registarskaOznaka;
    }

    // Getter i setter za marku
    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        if (marka == null || marka.trim().isEmpty()) {
            throw new IllegalArgumentException("Marka vozila ne sme biti prazna!");
        }

        this.marka = marka;
    }

    // Getter i setter za godinu proizvodnje
    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) {
        if (godinaProizvodnje < 1886 || godinaProizvodnje > 2026) {
            throw new IllegalArgumentException("Godina proizvodnje nije ispravna!");
        }

        this.godinaProizvodnje = godinaProizvodnje;
    }

    // Apstraktna metoda
    public abstract String getTipVozila();
    
    @Override
    public String prikaziInformacije() {
        return "Tip: " + getTipVozila()
                + ", Registracija: " + getRegistarskaOznaka()
                + ", Marka: " + getMarka()
                + ", Godina: " + getGodinaProizvodnje();
    }
}
