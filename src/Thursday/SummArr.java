package Thursday;

public class SummArr {
    static int[][] arr = {
            {1, 2, 3},
            {4, 10, 6},
            {7, 8, 9}
    };

    static void summ() {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum = sum + arr[i][j];
            }
        }
        System.out.println("Sum of Multi Array is: " + sum);
        System.out.println();
    }


    static void rowSum() {

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum = sum + arr[i][j];
            }
            System.out.println("Row " + i + "sum: " + sum);
            System.out.println();
        }
    }


    static void main() {
        summ();
        rowSum();
    }
}
