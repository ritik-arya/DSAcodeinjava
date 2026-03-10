public class NQueen {

    static int count = 0;

    public static void prints(char chessBo[][]) {
        count++;
        System.out.println("_______Nqueen________");
        for (int i = 0; i < chessBo.length; i++) {
            for (int j = 0; j < chessBo[0].length; j++) {
                System.out.print(chessBo[i][j] + " ");

            }

            System.out.println();
        }

    }

    public static boolean isSafe(char chess[][], int row, int col) {
        // vertically up

        for (int i = row - 1; i >= 0; i--) {
            if (chess[i][col] == 'Q') {
                return false;
            }

        }

        // diagonally left up
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (chess[i][j] == 'Q') {
                return false;
            }

        }
        // diagonally right up
        for (int i = row - 1, j = col + 1; i >= 0 && j < chess.length; i--, j++) {
            if (chess[i][j] == 'Q') {
                return false;
            }

        }
        return true;

    }
// for print one solution 
    public static boolean  Nqueen(char[][] chess, int row) {

        // base case

        if (chess.length == row) {
            // prints(chess);
            return true;
        }

        // recusive func
        for (int j = 0; j < chess.length; j++) {
            if (isSafe(chess, row, j)) {
                chess[row][j] = 'Q';
                if( Nqueen(chess, row + 1)){
                    return true;
                }
               //reursive  func call
                chess[row][j] = '_';// backtracking
            }

        }
        return false;

    }

    public static void main(String[] args) {
        int n = 4;
        char chessBo[][] = new char[n][n];
        for (int i = 0; i < chessBo.length; i++) {
            for (int j = 0; j < chessBo[0].length; j++) {
                chessBo[i][j] = '_';

            }

        }

       if( Nqueen(chessBo, 0)){
        System.out.println("Yes, have possible solution: ");
        prints(chessBo);

       }else{
        System.out.println("No have any solution : ");
       }
        System.out.println(count);

    }

}
