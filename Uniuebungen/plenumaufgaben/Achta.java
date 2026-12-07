package plenumaufgaben;

import java.util.*;

public class Achta {
    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);
        // Liste erzeugen
        // Hier fehlt Ihr Code

        ArrayList<String> liste = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            String eingabe = console.nextLine();
            // eingabe zur Liste hinzufügen:
            // Hier fehlt Ihr Code

            liste.add(eingabe);
        }

        int summe = 0;
        // for-each-Schleife über alle Elemente der Liste
        // Hier fehlt Ihr Code:

        for (String s : liste) {
            summe = summe
                    + // Länge des Stringelements. Hier fehlt Ihr Code:

                    s.length();

        }
        System.out.println("Gesamtlänge: " + summe);
    }

}
