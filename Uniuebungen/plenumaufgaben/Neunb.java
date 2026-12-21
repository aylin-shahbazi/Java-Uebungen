package plenumaufgaben;

public class Neunb {
    public static void main(String[] args) {
        // 2^4 = 16 Sterne, weil sich die Anzahl bei jedem Schritt verdoppelt
        System.out.println(sterne(4));
        // true, liest sich vorwaerts und rueckwaerts gleich
        System.out.println(istPalindrom("ANNASUSANNA"));
        // false wegen dem Z statt S in der Mitte
        System.out.println(istPalindrom("ANNASUZANNA"));
    }

    // Baut rekursiv einen String aus 2^n Sternen zusammen
    public static String sterne(int n) {
        if (n == 0) {
            return "*"; // Abbruchbedingung
        } else {
            // Macht doppelt so viele Aufrufe wie noetig, effizienter waere: String s = sterne(n - 1); return s + s;
            return sterne(n - 1) + sterne(n - 1);
        }
    }

    // Prueft rekursiv von aussen nach innen, ob ein Wort ein Palindrom ist
    public static boolean istPalindrom(String s) {
        if (s.length() <= 1) {
            return true; // leer oder 1 Buchstabe ist immer ein Palindrom
        } else {
            // Erstes und letztes Zeichen vergleichen, dann den Rest ohne beide Raender pruefen
            return s.charAt(0) == s.charAt(s.length() - 1) && istPalindrom(s.substring(1, s.length() - 1));
        }
    }
}
