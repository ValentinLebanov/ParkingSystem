
package parkingsystem;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class GlavniProzor extends JFrame {

    private ParkingMenadzer parkingMenadzer;

    private JPanel glavniPanel;
    private JPanel sadrzajPanel;
    private CardLayout cardLayout;

    public GlavniProzor() {

        parkingMenadzer = new ParkingMenadzer();

        setTitle("Parking Manager");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        napraviMeni();
        napraviSadrzaj();

        setVisible(true);
    }

    // Levi meni
    private void napraviMeni() {

        JPanel meni = new JPanel();
        meni.setBackground(new Color(35, 45, 60));
        meni.setPreferredSize(new Dimension(220, 0));
        meni.setLayout(new GridLayout(7, 1, 0, 10));
        meni.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel naslov = new JLabel("PARKING MANAGER");
        naslov.setForeground(Color.WHITE);
        naslov.setFont(new Font("Arial", Font.BOLD, 18));
        naslov.setHorizontalAlignment(SwingConstants.CENTER);

        JButton pocetna = napraviDugme("Početna");
        JButton parkiranje = napraviDugme("Parkiranje");
        JButton dodaj = napraviDugme("Dodaj vozilo");
        JButton lista = napraviDugme("Lista vozila");
        JButton izlaz = napraviDugme("Izlaz");

        pocetna.addActionListener(e ->
                cardLayout.show(sadrzajPanel, "pocetna"));

        parkiranje.addActionListener(e ->
                cardLayout.show(sadrzajPanel, "parkiranje"));

        dodaj.addActionListener(e ->
                cardLayout.show(sadrzajPanel, "dodaj"));

        lista.addActionListener(e ->
                cardLayout.show(sadrzajPanel, "lista"));

        izlaz.addActionListener(e -> System.exit(0));

        meni.add(naslov);
        meni.add(pocetna);
        meni.add(parkiranje);
        meni.add(dodaj);
        meni.add(lista);
        meni.add(new JLabel(""));
        meni.add(izlaz);

        add(meni, BorderLayout.WEST);
    }

    // Kreiranje dugmadi
    private JButton napraviDugme(String tekst) {

        JButton dugme = new JButton(tekst);

        dugme.setFont(new Font("Arial", Font.BOLD, 14));
        dugme.setFocusPainted(false);
        dugme.setBackground(new Color(55, 70, 90));
        dugme.setForeground(Color.WHITE);

        return dugme;
    }

    // Glavni deo prozora
    private void napraviSadrzaj() {

        cardLayout = new CardLayout();
        sadrzajPanel = new JPanel(cardLayout);

        sadrzajPanel.add(napraviPocetnu(), "pocetna");
        sadrzajPanel.add(napraviParkiranje(), "parkiranje");
        sadrzajPanel.add(napraviDodavanje(), "dodaj");
        sadrzajPanel.add(napraviListu(), "lista");

        add(sadrzajPanel, BorderLayout.CENTER);
    }

    // Pocetna stranica
    private JPanel napraviPocetnu() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel naslov = new JLabel(
                "Dobrodošli u Parking Manager",
                SwingConstants.CENTER
        );

        naslov.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel informacije = new JLabel(
                "<html><center>"
                + "Sistem za upravljanje parkingom<br><br>"
                + "Broj parking mesta: 10<br>"
                + "Slobodna mesta: "
                + parkingMenadzer.brojSlobodnihMesta()
                + "<br>Zauzeta mesta: "
                + parkingMenadzer.brojZauzetihMesta()
                + "</center></html>",
                SwingConstants.CENTER
        );

        informacije.setFont(new Font("Arial", Font.PLAIN, 18));

        panel.add(naslov, BorderLayout.NORTH);
        panel.add(informacije, BorderLayout.CENTER);

        return panel;
    }

    // Stranica parking mesta

private JPanel napraviParkiranje() {

    JPanel panel = new JPanel(new BorderLayout(15, 15));
    panel.setBackground(Color.WHITE);
    panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

    JLabel naslov = new JLabel("Parking mesta");
    naslov.setFont(new Font("Arial", Font.BOLD, 25));

    JPanel mestaPanel = new JPanel(new GridLayout(5, 2, 15, 15));
    mestaPanel.setBackground(Color.WHITE);

    for (ParkingMesto mesto : parkingMenadzer.getParkingMesta()) {

        JPanel mestoPanel = new JPanel(new BorderLayout(5, 5));
        mestoPanel.setBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY)
        );

        JLabel broj = new JLabel(
                "Parking mesto " + mesto.getBrojMesta(),
                SwingConstants.CENTER
        );

        broj.setFont(new Font("Arial", Font.BOLD, 17));

        JLabel status;

        if (mesto.isZauzeto()) {

            status = new JLabel("ZAUZETO", SwingConstants.CENTER);
            mestoPanel.setBackground(new Color(255, 220, 220));

        } else {

            status = new JLabel("SLOBODNO", SwingConstants.CENTER);
            mestoPanel.setBackground(new Color(210, 245, 220));
        }

        status.setFont(new Font("Arial", Font.BOLD, 15));

        mestoPanel.add(broj, BorderLayout.CENTER);
        mestoPanel.add(status, BorderLayout.SOUTH);

        mestaPanel.add(mestoPanel);
    }

    JLabel informacije = new JLabel(
            "Slobodna mesta: "
            + parkingMenadzer.brojSlobodnihMesta()
            + "     |     Zauzeta mesta: "
            + parkingMenadzer.brojZauzetihMesta()
    );

    informacije.setFont(new Font("Arial", Font.BOLD, 16));

    panel.add(naslov, BorderLayout.NORTH);
    panel.add(mestaPanel, BorderLayout.CENTER);
    panel.add(informacije, BorderLayout.SOUTH);

    return panel;
}


    // Stranica za dodavanje vozila

private JPanel napraviDodavanje() {

    JPanel panel = new JPanel(new BorderLayout(15, 15));
    panel.setBackground(Color.WHITE);
    panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

    JLabel naslov = new JLabel("Dodavanje vozila");
    naslov.setFont(new Font("Arial", Font.BOLD, 25));

    JPanel forma = new JPanel(new GridLayout(6, 2, 10, 15));
    forma.setBackground(Color.WHITE);

    // Izbor tipa vozila
    JComboBox<String> tipVozila = new JComboBox<>(
            new String[]{"Automobil", "Motocikl"}
    );

    // Unos podataka
    JTextField registracija = new JTextField();
    JTextField marka = new JTextField();
    JTextField godina = new JTextField();
    JTextField dodatniPodatak = new JTextField();

    forma.add(new JLabel("Tip vozila:"));
    forma.add(tipVozila);

    forma.add(new JLabel("Registarska oznaka:"));
    forma.add(registracija);

    forma.add(new JLabel("Marka vozila:"));
    forma.add(marka);

    forma.add(new JLabel("Godina proizvodnje:"));
    forma.add(godina);

    JLabel dodatniLabel = new JLabel("Broj vrata:");

    forma.add(dodatniLabel);
    forma.add(dodatniPodatak);

    JButton dodajDugme = napraviDugme("Parkiraj vozilo");

    forma.add(new JLabel(""));
    forma.add(dodajDugme);

    // Promena naziva dodatnog podatka
    tipVozila.addActionListener(e -> {

        if (tipVozila.getSelectedItem().equals("Automobil")) {
            dodatniLabel.setText("Broj vrata:");
            dodatniPodatak.setToolTipText("Unesite broj vrata");
        } else {
            dodatniLabel.setText("Kubikaza:");
            dodatniPodatak.setToolTipText("Unesite kubikazu");
        }

    });

    dodajDugme.addActionListener(e -> {

        try {

            String reg = registracija.getText().trim();
            String nazivMarke = marka.getText().trim();

            int godinaProizvodnje =
                    Integer.parseInt(godina.getText().trim());

            int dodatnaVrednost =
                    Integer.parseInt(dodatniPodatak.getText().trim());

            Vozilo vozilo;

            if (tipVozila.getSelectedItem().equals("Automobil")) {

                vozilo = new Automobil(
                        reg,
                        nazivMarke,
                        godinaProizvodnje,
                        dodatnaVrednost
                );

            } else {

                vozilo = new Motocikl(
                        reg,
                        nazivMarke,
                        godinaProizvodnje,
                        dodatnaVrednost
                );
            }

            String rezultat =
                    parkingMenadzer.parkirajVozilo(vozilo);

            JOptionPane.showMessageDialog(panel, rezultat);

            if (rezultat.startsWith("Vozilo je uspesno")) {
                osveziSadrzaj();
                cardLayout.show(sadrzajPanel, "dodaj");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    panel,
                    "Godina i dodatni podatak moraju biti brojevi!"
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    panel,
                    ex.getMessage()
            );
        }
    });

    panel.add(naslov, BorderLayout.NORTH);
    panel.add(forma, BorderLayout.CENTER);

    return panel;
}


    // Stranica sa listom vozila


private JPanel napraviListu() {

    JPanel panel = new JPanel(new BorderLayout(15, 15));
    panel.setBackground(Color.WHITE);
    panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

    JLabel naslov = new JLabel("Lista parkiranih vozila");
    naslov.setFont(new Font("Arial", Font.BOLD, 25));

    JTextArea lista = new JTextArea();
    lista.setFont(new Font("Arial", Font.PLAIN, 16));
    lista.setEditable(false);

    lista.setText(parkingMenadzer.prikaziSvaVozila());

    JButton ukloni = napraviDugme("Ukloni vozilo");
    JButton osvezi = napraviDugme("Osveži listu");

    JPanel dugmadPanel = new JPanel();
    dugmadPanel.setBackground(Color.WHITE);

    dugmadPanel.add(ukloni);
    dugmadPanel.add(osvezi);

    osvezi.addActionListener(e -> {
        lista.setText(parkingMenadzer.prikaziSvaVozila());
    });

    ukloni.addActionListener(e -> {

        String registracija = JOptionPane.showInputDialog(
                panel,
                "Unesite registarsku oznaku vozila:"
        );

        if (registracija != null && !registracija.trim().isEmpty()) {

            String rezultat =
                    parkingMenadzer.ukloniVozilo(registracija);

            JOptionPane.showMessageDialog(panel, rezultat);

            osveziSadrzaj();
            cardLayout.show(sadrzajPanel, "lista");
        }
    });

    panel.add(naslov, BorderLayout.NORTH);
    panel.add(lista, BorderLayout.CENTER);
    panel.add(dugmadPanel, BorderLayout.SOUTH);

    return panel;
}



private void osveziSadrzaj() {

    sadrzajPanel.removeAll();

    sadrzajPanel.add(napraviPocetnu(), "pocetna");
    sadrzajPanel.add(napraviParkiranje(), "parkiranje");
    sadrzajPanel.add(napraviDodavanje(), "dodaj");
    sadrzajPanel.add(napraviListu(), "lista");

    sadrzajPanel.revalidate();
    sadrzajPanel.repaint();
}

}
