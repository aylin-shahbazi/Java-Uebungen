package plenumaufgaben;

import java.util.*;
import java.awt.Point;

public class Ueben {

    public static void main(String[] args) {

        ArrayList<Point> punkte = new ArrayList<>();
        punkte.add(new Point(5, 3));
        punkte.add(new Point(6, 2));
        Point p = punkte.get(1);
        System.out.println(punkte.toString());

        ArrayList<String> list = new ArrayList<>();
        System.out.println("list = " + list);
        list.add("Fakultät IV");
        System.out.println("list = " + list);
        list.add("Informatik");
        System.out.println("list = " + list);
        list.add("Programmieren");
        System.out.println("list = " + list);
        list.add("Collections");
        System.out.println("list = " + list);

    }

}
