
package parkingsystem;

import java.util.ArrayList;

public class ParkingMenadzer {

    // Lista svih parking mesta
    private ArrayList<ParkingMesto> parkingMesta;

    // Lista svih parkiranih vozila
    private ArrayList<Vozilo> parkiranaVozila;

    // Konstruktor
    public ParkingMenadzer() {

        parkingMesta = new ArrayList<>();
        parkiranaVozila = new ArrayList<>();

        // Kreiranje 10 parking mesta
        for (int i = 1; i <= 10; i++) {
            parkingMesta.add(new ParkingMesto(i));
        }
    }

    // Parkiranje vozila
    public String parkirajVozilo(Vozilo vozilo) {

        if (vozilo == null) {
            return "Vozilo nije ispravno!";
        }

        // Provera da li vozilo vec postoji na parkingu
        for (Vozilo v : parkiranaVozila) {
            if (v.getRegistarskaOznaka().equalsIgnoreCase(
                    vozilo.getRegistarskaOznaka())) {
                return "Ovo vozilo je vec parkirano!";
            }
        }

        // Pronalaženje slobodnog mesta
        for (ParkingMesto mesto : parkingMesta) {

            if (!mesto.isZauzeto()) {

                mesto.parkiraj(vozilo);
                parkiranaVozila.add(vozilo);

                return "Vozilo je uspesno parkirano na mestu broj "
                        + mesto.getBrojMesta() + ".";
            }
        }

        return "Parking je popunjen!";
    }

    // Uklanjanje vozila sa parkinga
    public String ukloniVozilo(String registarskaOznaka) {

        if (registarskaOznaka == null
                || registarskaOznaka.trim().isEmpty()) {
            return "Unesite registarsku oznaku!";
        }

        for (ParkingMesto mesto : parkingMesta) {

            Vozilo vozilo = mesto.getVozilo();

            if (vozilo != null && vozilo.getRegistarskaOznaka()
                    .equalsIgnoreCase(registarskaOznaka.trim())) {

                mesto.oslobodiMesto();
                parkiranaVozila.remove(vozilo);

                return "Vozilo je uspesno uklonjeno sa parkinga.";
            }
        }

        return "Vozilo nije pronadjeno!";
    }

    // Prikaz svih parking mesta
    public ArrayList<ParkingMesto> getParkingMesta() {
        return new ArrayList<>(parkingMesta);
    }

    // Prikaz svih parkiranih vozila
    public String prikaziSvaVozila() {

        if (parkiranaVozila.isEmpty()) {
            return "Trenutno nema parkiranih vozila.";
        }

        String rezultat = "";

        // Polimorfizam: Vozilo je roditeljski tip
        for (Vozilo vozilo : parkiranaVozila) {
            rezultat += vozilo.prikaziInformacije() + "\n";
        }

        return rezultat;
    }

    // Broj slobodnih parking mesta
    public int brojSlobodnihMesta() {

        int broj = 0;

        for (ParkingMesto mesto : parkingMesta) {
            if (!mesto.isZauzeto()) {
                broj++;
            }
        }

        return broj;
    }

    // Broj zauzetih parking mesta
    public int brojZauzetihMesta() {
        return parkingMesta.size() - brojSlobodnihMesta();
    }
}
