package plenumaufgaben;

import java.util.*;

public class Ueben {

    public static void main(String[] args) {

        System.out.println(fakultaetIter(5));
        System.out.println(fakultaetRek(5));

    }

    public static long fakultaetIter(int n) {
        long produkt = 1;
        for (int i = 1; i <= n; i++) {
            produkt *= i;
        }
        return produkt;
    }

    public static long fakultaetRek(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * fakultaetRek(n - 1);
        }

    }

}
