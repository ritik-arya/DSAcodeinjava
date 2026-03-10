
public class sudokuSolver {

    public static void printLine(int n) {
        for (int i = 0; i < n + 1; i++) {
            System.out.print(" _");

        }
        System.out.println();
    }
    

    public static void print(int soduku[][]) {

        printLine(soduku[0].length);
        
        for (int i = 0; i < soduku.length; i++) {
            for (int j = 0; j < soduku[0].length; j++) {
                if (j == 0) {
                    System.out.print("| " + soduku[i][j] + " ");
                } else if (j == soduku[0].length - 1) {
                    System.out.print(soduku[i][j] + " |");
                } else {
                    System.out.print(soduku[i][j] + " ");
                }
            }
            System.out.println("");

        }
         printLine(soduku[0].length);
    }

    public static boolean isSafe(int soduku[][], int row, int col, int digit) {
        // row
        for (int i = 0; i <= 8; i++) {
            if (soduku[i][col] == digit) {
                return false;
            }

        }
        // for col
        for (int j = 0; j <= 8; j++) {
            if (soduku[row][j] == digit) {
                return false;
            }
        }

        // for the grid
        // find starting row && col

        int SR = (row / 3) * 3;
        int SC = (col / 3) * 3;

        for (int i = SR; i < SR + 3; i++) {
            for (int j = SC; j < SC + 3; j++) {
                if (soduku[i][j] == digit) {
                    return false;
                }

            }

        }
        return true;

    }

    public static boolean sudokuSolve(int soduku[][], int row, int col) {
        // base case
        if (row == 9) {
            return true;
        }

        // recursive function

        int nextRow = row, nextCol = col + 1;
        if (col + 1 == 9) {
            nextRow = row + 1;
            nextCol = 0;
        }
        if (soduku[row][col] != 0) {
            return sudokuSolve(soduku, nextRow, nextCol);

        }
        for (int digit = 1; digit <= 9; digit++) {
            if (isSafe(soduku, row, col, digit)) {
                soduku[row][col] = digit;
                if (sudokuSolve(soduku, nextRow, nextCol)) {// solution exist
                    return true;
                }
                soduku[row][col] = 0;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int sudoku[][] = {
                { 0, 0, 8, 0, 0, 0, 0, 0, 0 },
                { 4, 9, 0, 1, 5, 7, 0, 0, 2 },
                { 0, 0, 3, 0, 0, 4, 1, 9, 0 },
                { 1, 8, 5, 0, 7, 0, 0, 2, 0 },
                { 0, 0, 0, 0, 2, 0, 0, 6, 0 },
                { 9, 6, 0, 4, 0, 5, 3, 0, 0 },
                { 0, 3, 0, 0, 6, 2, 0, 0, 4 },
                { 0, 4, 9, 0, 3, 0, 0, 5, 7 },
                { 8, 2, 7, 0, 0, 9, 0, 1, 3 }

        };
        if (sudokuSolve(sudoku, 0, 0)) {
            System.out.println("Solution exist");
            print(sudoku);
        } else {
            System.out.println(" Solution does not exist");
        }

    }

}
