import java.util.Scanner;
 public class searrchWeekname {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your day in the Week:  ");
        int day=sc.nextInt();
          switch (day) {
            case 1:System.out.println("Sunday");
                break;
            case 2:System.out.println("Monday");
                break;
            case 3:System.out.println("Teusday");
                break;
            case 4:System.out.println("Wednesday");
                break;
            case 5:System.out.println("Thusday");
                break;
            case 6:System.out.println("Friday");
                break;
            case 7:System.out.println("Sutarday");
                break;
            default:
               System.out.println("its not week no;");
        }
    }
}
