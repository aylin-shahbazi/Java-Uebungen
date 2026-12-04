package plenumaufgaben; 

import java.util.*; // Holt unter anderem den Scanner für die Eingabe

public class PascalsDreieck {
    public static void main(String[] args) {

        // Scanner anlegen, um Zahlen aus der Konsole einzulesen
        Scanner input = new Scanner(System.in);
        System.out.print("Wie viele Zeilen? ");
        int n = input.nextInt(); // Anzahl der Zeilen vom Nutzer holen

        // Zweidimensionales Array anlegen, die innere Länge kommt gleich pro Zeile extra
        int[][] dreieck = new int[n][];

        // Geht Zeile für Zeile durch das Dreieck
        for (int i = 0; i < n; i++) {

            // Zeile i hat i + 1 Elemente (Zeile 0 hat 1 Zahl, Zeile 1 hat 2 Zahlen usw.)
            dreieck[i] = new int[i + 1];

            // Links und rechts außen steht beim Pascalschen Dreieck immer eine 1
            dreieck[i][0] = 1;
            dreieck[i][i] = 1;

            // Füllt nur die Zahlen in der Mitte aus, falls die Zeile lang genug ist
            for (int j = 1; j < i; j++) {

                // Jede Zahl ist die Summe der beiden Zahlen direkt darüber
                dreieck[i][j] = dreieck[i - 1][j - 1] + dreieck[i - 1][j];

            }
        }

        // Gibt das fertige Dreieck Zeile für Zeile aus
        for (int i = 0; i < dreieck.length; i++) {
            for (int j = 0; j < dreieck[i].length; j++) {
                System.out.print(dreieck[i][j] + " ");
            }
            System.out.println(); // Nach jeder Zeile einmal Zeilenumbruch
        }

        input.close(); // Scanner wieder zumachen, ist sauberer so

    }
}
