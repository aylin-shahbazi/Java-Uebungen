package plenumaufgaben;

import java.awt.Point;
import java.util.Arrays;

public class Siebenfi {

    public static void main(String[] args) {
        // Array mit den gegebenen Point-Objekten anlegen
        Point[] points = {
            new Point(8, 5),
            new Point(-3, 6),
            new Point(17, 0),
            new Point(4, 4)
        };

        // Methode aufrufen, die das Point-Array in ein String-Array umwandelt
        String[] sarr = convertToStrings(points);

        // Ausgabe im Format [(8, 5), (-3, 6), (17, 0), (4, 4)]
        System.out.println(Arrays.toString(sarr));
    }

    public static String[] convertToStrings(Point[] points) {
        // Neues String-Array mit genau so vielen Plätzen wie points anlegen
        String[] sarr = new String[points.length];

        // Jedes Point-Objekt durchgehen und in "(x, y)" umwandeln
        for (int i = 0; i < points.length; i++) {
            sarr[i] = "(" + points[i].x + ", " + points[i].y + ")";
        }

        // Fertiges String-Array zurückgeben
        return sarr;
    }
}
