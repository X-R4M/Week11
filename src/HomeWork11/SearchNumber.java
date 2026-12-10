package HomeWork11;

public class SearchNumber {
    static void main(String[] args) {
        int [][] array = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        System.out.println("Array:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }

        int target = 7;
        boolean found = false;
        
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] == target) {
                    System.out.println("Number " + target + " found");
                    System.out.println("Row " + i);
                    System.out.println("column " + j);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Number not found");
        }
    }
}
