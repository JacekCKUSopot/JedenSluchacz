import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JedenSluchacz {
    public static void main(String[] args) {
        JFrame ramka = new JFrame("Jeden słuchacz");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        JButton przyciskA = new JButton("Przycisk A");
        JButton przyciskB = new JButton("Przycisk B");
        JLabel wynik = new JLabel("Oczekuję na kliknięcie");

        panel.add(przyciskA);
        panel.add(przyciskB);
        panel.add(wynik);

        ramka.add(panel);
        ramka.pack();
        ramka.setLocationRelativeTo(null);
        ramka.setVisible(true);

        // pierwsza wersja ActionListener - odczytuje napis z klikniętej kontrolki
        ActionListener sluchaczWersja1 = new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String polecenie = e.getActionCommand(); // odczytuję napis z klikniętej kontrolki
                if (polecenie.equals("Przycisk A")) {
                    wynik.setText("Naciśnięto przycisk A");
                } else if (polecenie.equals("Przycisk B")) {
                    wynik.setText("Naciśnięto przycisk B");
                }
            }
        };

        // druga wersja ActionListener - odczytuje całą klikniętą kontrolkę
        ActionListener sluchaczWersja2 = new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                Object zrodlo = e.getSource(); // odczytuję całą klikniętą kontrolkę
                if (zrodlo == przyciskA) {
                    wynik.setText("Naciśnięto przycisk A");
                } else if (zrodlo == przyciskB) {
                    wynik.setText("Naciśnięto przycisk B");
                }
            }
        };

        // jeden słuchacz obsługuje oba przyciski
//        przyciskA.addActionListener(sluchaczWersja1);
//        przyciskB.addActionListener(sluchaczWersja1);
        przyciskA.addActionListener(sluchaczWersja2);
        przyciskB.addActionListener(sluchaczWersja2);
    }
}