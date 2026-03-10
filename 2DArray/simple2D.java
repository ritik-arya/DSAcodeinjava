
import java.util.Scanner;

public class simple2D {

    public static void twoDArray(int matrix[][], int key) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == key) {
                    System.out.print(" yes present  at index of " + "( " + i + "," + j + ")");
                }

            }

        }

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 3;
        int m = 3;
        int matrix[][] = new int[n][m];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = in.nextInt();
            }

        }
        twoDArray(matrix, 5);

    }

}
