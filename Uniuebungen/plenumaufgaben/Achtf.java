package plenumaufgaben;

// Importiert Klassen für Datei-Ein-/Ausgabe (z. B. File, FileNotFoundException)
import java.io.*;
// Importiert Hilfsklassen wie Scanner und HashMap
import java.util.*;

public class Achtf {
    // throws FileNotFoundException: Falls "SongText.txt" nicht gefunden wird,
    // wird der Fehler einfach nach oben weitergegeben statt hier abgefangen
    public static void main(String[] args) throws FileNotFoundException {
        
        // Erstellt eine HashMap, um zu jedem Wort (Key: String) 
        // die Häufigkeit (Value: Integer) zu speichern
        HashMap<String, Integer> words = new HashMap<>();

        // Öffnet die Datei "SongText.txt" zum Einlesen mit einem Scanner
        Scanner input = new Scanner(new File("SongText.txt"));
        
        // Läuft so lange weiter, wie noch mindestens ein weiteres Wort in der Datei steht
        while (input.hasNext()) {
            // Liest das nächste Wort (getrennt durch Leerzeichen oder Zeilenumbrüche) ein
            String word = input.next();
            
            // Prüft, ob das Wort schon als Schlüssel in der HashMap existiert
            if (words.containsKey(word)) {
                // Aktuellen Zählerstand für dieses Wort abrufen
                int count = words.get(word);
                // Zähler um 1 erhöhen
                count++;
                // Den neuen Zählerstand für das Wort in der Map überschreiben
                words.put(word, count);
            } else {
                // Das Wort kommt zum ersten Mal vor -> mit Zählerstand 1 neu anlegen
                words.put(word, 1);
            }
        }
        
        // Schließt den Scanner und gibt die Datei-Ressource wieder frei
        input.close();
        
        // Gibt die komplette HashMap auf der Konsole aus (z. B. {Hallo=2, Welt=1})
        System.out.println(words);
    }
}

