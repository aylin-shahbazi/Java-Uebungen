package plenumaufgaben;

import java.util.*;

public class Ueben {

    public static void main(String[] args) {

        double[][] temperaturen = new double[3][5];
        temperaturen[0][3] = 23.5;
        temperaturen[2][0] = 19.0;

        print(temperaturen);
        System.out.println(Arrays.deepToString(temperaturen));
    }
    public static void print(double[][] grid) {

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

}
