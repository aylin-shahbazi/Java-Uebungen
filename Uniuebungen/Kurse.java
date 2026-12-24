import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Formatter;
import java.util.Locale;
import java.util.Scanner;

public class Kurse {
    public static void main(String[] args) throws FileNotFoundException {
        // US-Format für die Ausgabe (Punkt als Dezimaltrennzeichen)
        Locale enUS = Locale.of("en", "US");
        // Deutsches Format für das Einlesen (Komma als Dezimaltrennzeichen)
        Locale deDE = Locale.of("de", "DE");

        // Ausgabedatei öffnen und einen Formatter mit US-Format dranhängen
        PrintStream output = new PrintStream(new File("Kurse.en.csv"));
        Formatter formatter = new Formatter(output, enUS);

        // Eingabedatei zum Lesen öffnen
        Scanner input = new Scanner(new File("Kurse.csv"));

        // Erste Zeile (Kopfzeile) lesen, Semikolons zu Kommas machen und schreiben
        if (input.hasNextLine()) {
            String line = input.nextLine();
            formatter.format("%s%n", line.replaceAll(";", ","));
        }

        // Alle restlichen Zeilen durchgehen
        while (input.hasNextLine()) {
            String line = input.nextLine();
            // Zeile an den Semikolons in Spalten zerlegen
            String[] arr = line.split(";");

            // Erste Spalte (Datum) unverändert ausgeben
            formatter.format("%s", arr[0]);

            // Die nächsten zwei Spalten (Kurse) als deutsche Zahlen lesen
            // und mit Punkt und zwei Nachkommastellen ausgeben
            for (int i = 1; i <= 2; i++) {
                Scanner kursScan = new Scanner(arr[i]);
                kursScan.useLocale(deDE);
                formatter.format(",%.2f", kursScan.nextDouble());
                kursScan.close();
            }

            // Zeilenumbruch am Ende der CSV-Zeile
            formatter.format("%n");
        }

        // Streams sauber schließen, damit nichts verloren geht
        input.close();
        formatter.close();
    }
}

