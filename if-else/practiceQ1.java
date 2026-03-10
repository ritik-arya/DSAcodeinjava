import java.util.Scanner;
import  java.lang.Math;
public class practiceQ1 {
    public static void main(String[] argh) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt(); // number of queries

        for (int i = 0; i < q; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();

            int sum = a;
            for (int j = 0; j < n; j++) {
                sum += (int) Math.pow(2, j) * b;
                System.out.print(sum + " ");
            }
            System.out.println();
        }

        sc.close();

    }
}
