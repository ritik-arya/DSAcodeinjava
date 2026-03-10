public class spiralMatrix {
    public static void SpiralMt(int Matrix[][]) {
        int Srow = 0;
        int Erow = Matrix.length-1;
        int Scol = 0;
        int Ecol = Matrix[0].length-1;
        while (Srow <= Erow && Scol <= Ecol) {
            // top -> common is Srow
            for (int j = Scol; j <= Ecol; j++) {
                System.out.print(Matrix[Srow][j] + " ");
            }
            // right common is Ecol
            for (int i = Srow + 1; i <= Erow; i++) {
                System.out.print(Matrix[i][Ecol] + " ");

            }
            // bottom -> common is Erow
            for (int j = Ecol - 1; j >= Scol; j--) {
                if(Srow==Erow){
                    return;
                }
                System.out.print(Matrix[Erow][j] + " ");
            }
            // right -> common is Scol

            for (int i = Erow - 1; i >= Srow + 1; i--) {
                if(Srow==Erow){
                    return;
                }
                System.out.print(Matrix[i][Scol] + " ");

            }
            Srow++;
            Erow--;
            Scol++;
            Ecol--;
        }
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 }
        };
        SpiralMt(matrix);
    }

}
