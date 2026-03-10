import java.util.Scanner;

public class checkNoEqualToten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
           int count = 0;
        for (int i = 1; i <= N; i++) {
            int j = i;
            int sum = 0;

            while (j > 0) {
                int disit = j % 10;
                sum = sum + disit;
                j = j / 10;
            }

            if (sum == 10) {
                System.out.print(i + " ");
                 count=count+1;
            }
        }
        System.out.println("\n"+count);

    }

}
