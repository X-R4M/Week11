package Thursday;

import java.util.Arrays;

public class MultiArr {
    static void main() {
        int [][] emptyArr = new int [2][];
        emptyArr[0] = new int [2];
        emptyArr[1] = new int [3];
        emptyArr[0][0] = 1;
        emptyArr[0][1] = 2;
        emptyArr[1][0] = 3;
        emptyArr[1][1] = 4;
        emptyArr[1][2] = 5;
        System.out.println(Arrays.deepToString(emptyArr));

        int [][] arr = {
                {2, 4, 6, 7, 10},
                {3, 9, 12},
                {1, 2, 4, 8, 16}
        };
        int a = arr.length; //length of array (rows only, we don't need columns)
        int b = arr[0].length; //length of array (length of first row, counts how many components are there)
        System.out.println(a);
        System.out.println(b);

        System.out.println(Arrays.deepToString(arr));

        for (int i = 0; i < arr.length; i++) {
            System.out.println();
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
        }
    }
}
