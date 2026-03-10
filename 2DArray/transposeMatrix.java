public class transposeMatrix {
    public static void printMt(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 2, 3, 5 }, {
                        6, 7, 8
                }
        };
        printMt(matrix);
        int row = matrix.length;
        int col = matrix[0].length;
        int trancepose[][] = new int[col][row];
     for (int i = 0; i < row; i++) {
            for (int j = 0; j <col ; j++) {
                trancepose[j][i] = matrix[i][j];
            }

        }
        printMt(trancepose);

    }

}
