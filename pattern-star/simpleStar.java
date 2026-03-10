import  java.util.*;
class  simpleStar{
    public static void star(int n){
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
            
        }
    }

    
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter youe no: ");
        int n=input.nextInt();
        star(n);


    }
    
}