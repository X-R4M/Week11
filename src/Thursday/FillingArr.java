package Thursday;

import java.util.Arrays;
import java.util.Scanner;

public class FillingArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Empty array with 4 rows
        int [][] emptyArr = new int [4][4];
        //Filling 1st row
        emptyArr[0][0] = 1;
        emptyArr[0][1] = 2;
        emptyArr[0][2] = 3;
        emptyArr[0][3] = 4;

        //filling 2nd row
        emptyArr[1][0] = 5;
        emptyArr[1][1] = 6;
        emptyArr[1][2] = 7;
        emptyArr[1][3] = 8;

        //Filling 3rd row
        emptyArr[2][0] = 9;
        emptyArr[2][1] = 10;
        emptyArr[2][2] = 11;
        emptyArr[2][3] = 12;

        //Filling 4th row
        emptyArr[3][0] = 13;
        emptyArr[3][1] = 14;
        emptyArr[3][2] = 15;
        emptyArr[3][3] = 16;

        System.out.println(Arrays.deepToString(emptyArr));

        int [][] arr = new int [2][2];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println();
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
        }
        System.out.println();
        System.out.println(Arrays.deepToString(arr));
    }
}
