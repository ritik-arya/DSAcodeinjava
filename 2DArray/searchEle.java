public class searchEle {
    public static boolean searchBL(int matrix[][], int key) {// BL means Bottom Left stair
        int row = 0;
        int col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == key) {
                System.out.println("Found Element At (" + row + "," + col + ")");
                return true;
            } else if (matrix[row][col] > key) {
                col--;

            } else {
                row++;
            }
        }
        return false;
    }
    public static boolean searchTR(int matrix[][], int key) {// TR means Top Right stair
        int row = matrix.length - 1;
        int col = 0;
        System.out.println(matrix[row][col]);
        while (row >=0 && col <matrix[0].length-1) {

            if (matrix[row][col] == key) {
                System.out.println("Found Element At (" + row + "," + col + ")");
                return true;
            } else if (matrix[row][col] < key) {
                col++;

            } else {
                row--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int matrix[][] = {
                {
                        10, 20, 30, 40
                },
                {
                        15, 25, 35, 45
                },
                {
                        27, 29, 37, 48
                },
                {
                        32, 33, 39, 50
                }
        };
        int key=33;
        System.out.println(searchTR(matrix, key));

    }

}
