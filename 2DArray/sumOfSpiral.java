public class sumOfSpiral {

    // brute approch
    public static void SumOfDidonal(int matrix[][]) {
        int n = matrix.length;
        int m = matrix[0].length;
        int primary = 0;
        int secondary = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == j) {
                    primary = primary + matrix[i][j];
                }
                if ((i + j == n - 1) && (i != j)) {
                    secondary = secondary + matrix[i][j];
                }

            }

        }
        System.out.println("Sum of Primary :  " + primary);
        System.out.println("Sum of Secondary :  " + secondary);
    }
    // optimal approch

    public static int sumOfDig(int matrix[][]) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {

            sum = sum + matrix[i][i];
            if (i != matrix.length - i - 1) {
                sum = sum + matrix[i][matrix.length - i - 1];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 }, {
                        13, 14, 15, 16
                }
        };
        // SumOfDidonal(matrix);
        System.out.println("Sum of diagonal is:  " + sumOfDig(matrix));

    }

}
