package plenumaufgaben;

import java.util.*;

public class Ueben {

    public static void main(String[] args) {

        ArrayList<Integer> liste = new ArrayList<>();

        liste.add(10);
        liste.add(20);

        Collections.addAll(liste, 30, 40, 50);
        System.out.println(liste);
        int suche = Collections.binarySearch(liste, 30);
        System.out.println("Index von 30: " +suche);
        int minimum = Collections.min(liste);
        System.out.println("Min: " + minimum);

    }

}
