import java.util.Scanner;

public class yourLeapYear {
    public static void main(String[] args) {
        System.out.println("hii");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Year:  ");
        int year = sc.nextInt();
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    System.out.println("Is Leap year" + "  "+year);
                } else {
                    System.out.println("Is Not Leap Year");
                }
            } else {
                System.out.println("Is Leap Year"+"  " +year);
            }
        } else {
            System.out.println("Is Not Leap Year");
        }
    }

}
