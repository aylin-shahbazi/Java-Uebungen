package plenumaufgaben;

import java.util.*;

public class Ueben {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.GERMANY);
        formatter.format("%,10.2f%n", 1203.59);
        String s = sb.toString();
        System.out.println(s);





    }

}
