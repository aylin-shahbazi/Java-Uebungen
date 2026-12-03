package plenumaufgaben;

public class Siebenfii {
    public static void main(String[] args) {
        // Ruft wordCount mit einem Beispielsatz auf und gibt die Wortanzahl aus
        System.out.println(wordCount("The quick brown fox"));
    }

    // Nimmt einen String entgegen und gibt die Anzahl der durch Leerzeichen
    // getrennten Wörter zurück
    public static int wordCount(String s) {
        // s.split(" ") zerlegt den Text an jedem Leerzeichen in ein String-Array;
        // .length liefert dann direkt, wie viele Teile entstanden sind
        return s.split(" ").length;
    }
}
