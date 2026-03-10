import java.util.Scanner;

public class howManyPrimeNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        if (N == 2) {
            System.out.println(N + "Is prime number");

        } else {

            for (int i =2; i <= N; i++) {
                boolean flash=true;
                for (int j = 2; j <= Math.sqrt(i); j++) {
                    if (i% j == 0) {
                       flash=false; 
                       break;
                    }
                }
                if(flash){
                    System.out.print(i+" ");
                }
            }

        }
    }

}
