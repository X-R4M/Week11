package Tuesday;

import java.util.Scanner;

public class Massive3x3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3];
        int sum = 0;
        int n = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
              a[i][j] = n++;
              sum += a[i][j];
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Sum: " + sum);
    }
}
