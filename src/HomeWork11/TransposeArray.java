package HomeWork11;

public class TransposeArray {
    static void main(String[] args) {
        int[][] array = {
                {1, 2},
                {3, 4},
                {5, 6}
        };
        System.out.println("Original array:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        int[][] transposed = new int[2][3];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                transposed[j][i] = array[i][j];
            }
        }
        System.out.println();
        System.out.println("Transposed array:");
        for (int i = 0; i < transposed.length; i++) {
            for (int j = 0; j < transposed[i].length; j++) {
                System.out.print(transposed[i][j] + " ");
            }
            System.out.println();
        }
    }
}