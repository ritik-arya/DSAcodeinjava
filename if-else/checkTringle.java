import java.util.Scanner;

public  class  checkTringle{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter first Angle: ");
        int Ang1 =sc.nextInt();
        System.out.print("Enter Second Angle: ");
        int Ang2 =sc.nextInt();
       System.out.print("Enter Third Angle: ");
        int Ang3 =sc.nextInt();

        if(Ang1==Ang2 && Ang1==Ang3 ){
            System.out.println("Equilateral");
        }else if(Ang1==Ang2|| Ang1==Ang3 || Ang2==Ang3){
            System.out.println("Isosceles");
        }else{
            System.out.println("scales");
        }

    }
}