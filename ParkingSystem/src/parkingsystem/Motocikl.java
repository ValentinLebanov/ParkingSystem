
package parkingmanager;

public class Motocikl extends Vozilo {

    private int kubikaza;

    public Motocikl(String registarskaOznaka, String marka,
                    int godinaProizvodnje, int kubikaza) {

        super(registarskaOznaka, marka, godinaProizvodnje);
        setKubikaza(kubikaza);
    }

    public int getKubikaza() {
        return kubikaza;
    }

    public void setKubikaza(int kubikaza) {
        if (kubikaza <= 0) {
            throw new IllegalArgumentException(
                "Kubikaza mora biti veca od 0!"
            );
        }

        this.kubikaza = kubikaza;
    }

    @Override
    public String getTipVozila() {
        return "Motocikl";
    }
}
