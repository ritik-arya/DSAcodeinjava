
import java.util.Scanner;

public class EmpAllowance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("What type of job do you do,\n");
        System.out.print("Like Manager/Staff/Worker:  ");
        String type = sc.nextLine();
        System.out.print("Enter Your Basic salary:   ");
        int Bsalary = sc.nextInt();
        System.out.println("Enter your Experiance:   ");
        int Ex = sc.nextInt();
        double Gsalary;
        int hra;
        int da;
        int bonus;
        int tax;
        int taxPer;

        if (type.equalsIgnoreCase("manager")) {
            hra = (Bsalary * 20) / 100;
            da = (Bsalary * 15) / 100;
            if (Ex >= 10) {
                bonus = (int) (Bsalary * 0.1);
            } else if (Ex >= 5) {
                bonus = (int) (Bsalary * 0.05);
            } else {
                bonus = 0;
            }
            Gsalary = Bsalary + hra + da + bonus;
            if (Gsalary >= 100000) {
                taxPer = 10;
                tax = (int) (Gsalary * 0.1);
            } else if (Gsalary >= 60000 && Gsalary < 100000) {
                taxPer = 5;
                tax = (int) (Gsalary * 0.05);
            } else {
                taxPer = 0;
                tax = 0;
            }
            int netSalary = (int) (Gsalary - tax);
            System.out.println(
                    "Your Gross Salary is:  " + Gsalary
                            + ((Gsalary > 50000) ? "  Higher Earner" : "   Modrate Earner"));
            System.out.println(
                    "Your Net Salary with " + taxPer + "% tax:   " + netSalary
                            + ((netSalary > 80000) ? "  Higher " : "   Avrage "));
        } else if (type.equalsIgnoreCase("staff")) {
            hra = (Bsalary * 15) / 100;
            da = (Bsalary * 10) / 100;
            if (Ex >= 10) {
                bonus = (int) (Bsalary * 0.1);
            } else if (Ex >= 5) {
                bonus = (int) (Bsalary * 0.05);

            } else {
                bonus = 0;
            }
            Gsalary = Bsalary + hra + da + bonus;
            if (Gsalary >= 100000) {
                taxPer = 10;
                tax = (int) (Gsalary * 0.1);
            } else if (Gsalary >= 60000 && Gsalary < 100000) {
                tax = (int) (Gsalary * 0.05);
                taxPer = 5;
            } else {
                taxPer = 0;
                tax = 0;
            }
            int netSalary = (int) (Gsalary - tax);

            System.out.println(
                    "Your Gross Salary is:  " + Gsalary
                            + ((Gsalary > 50000) ? "  Higher Earner" : "    Modrate Earner"));
            System.out.println(
                    "Your Net Salary with " + taxPer + "% tax:   " + netSalary
                            + ((netSalary > 80000) ? "  Higher " : "   Avrage "));
        } else if (type.equalsIgnoreCase("worker")) {
            hra = (Bsalary * 10) / 100;
            da = (Bsalary * 5) / 100;
            if (Ex >= 10) {
                bonus = (int) (Bsalary * 0.1);
            } else if (Ex >= 5) {
                bonus = (int) (Bsalary * 0.05);
            } else {
                bonus = 0;
            }
            Gsalary = Bsalary + hra + da + bonus;
            if (Gsalary >= 100000) {
                taxPer = 10;
                tax = (int) (Gsalary * 0.1);
            } else if (Gsalary >= 60000 && Gsalary < 100000) {
                tax = (int) (Gsalary * 0.05);
                taxPer = 5;
            } else {
                taxPer = 0;
                tax = 0;

            }
            int netSalary = (int) (Gsalary - tax);
            System.out.println(
                    "Your Gross Salary is:  " + Gsalary
                            + ((Gsalary > 50000) ? "   Higher Earner" : "    Modrate Earner"));
            System.out.println(
                    "Your Net Salary with " + taxPer + "% tax:   " + netSalary
                            + ((netSalary > 80000) ? "  Higher" : "   Avrage "));
        } else {
            System.out.println("Sorry,  You are not member of this Company");
        }

    }

}
