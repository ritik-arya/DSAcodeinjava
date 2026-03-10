import java.util.Scanner;

public class patterprinting {

    public static void hollowRectengle(int totRow ,int totCol){
           for (int i = 0; i <totRow ; i++) {
            for (int j = 0; j <totCol; j++) {
                if(i==0||i==totRow-1|| j==0|| j==totCol-1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            
        }
    }

    //Invert And Roteted Half peramid
     public static void InvertHalfPiramid(int n){
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=n-i; j++) {
                System.out.print(" "); 
            }
            for (int j = 1; j <=i; j++) {
                System.out.print("*");   
            }
            System.out.println();
            
        }
     }

public static void Invert_Half_piramid(int n){
    for (int i = 1; i <=n; i++) {
        for (int j = 1; j <=n-i+1; j++) {
            System.out.print(j);
            
        }
        System.out.println();
        
    }
}
public static void Floyed_piramid(int n){
    int k=1;
    for (int i = 1; i <=n; i++) {
        for (int j = 1; j <=i; j++) {
            System.out.print(k+" ");
            k++;
        }
        System.out.println();
        
    }
}
public static void  zero_One_Trangle(int n){
    for (int i = 1; i <=n; i++) {
              for (int j = 1; j <=i; j++) {
                if((i+j)%2==0){
                    System.out.print("1 ");

                }else{
                    System.out.print("0 ");
                }
                
              }   
              System.out.println();     
    }
}

public static void Butter_Fly_pattern( int n){
    for (int i = 1; i <=n; i++) {
        for (int j = 1; j <=i; j++) {
            System.out.print("*");
        }
        for (int j = 1; j <=2*(n-i); j++) {
            System.out.print(" ");
        }
        for (int j = 1; j <=i; j++) {
            System.out.print("*");
        }
      System.out.println();  
    }
    for (int i = n-1; i >=1; i--) {
        for (int j = 1; j <=i; j++) {
            System.out.print("*");
        }
        for (int j = 1; j <=2*(n-i); j++) {
            System.out.print(" ");
        }
        for (int j = 1; j <=i; j++) {
            System.out.print("*");
        }
      System.out.println();  
    }
}
public static  void Solid_RHOMBUS( int n){
    for (int i = 1; i <=n; i++) {

        for (int j = 1; j <=n-i ; j++) {
            System.out.print(" ");   
        }
        for (int j = 1; j <=n; j++) {
            System.out.print("*");
            
        }
        System.out.println();
        
    }
}
public static void Hollow_Solid_Rombus( int n){
    for (int i = 1; i <=n; i++) {
        for (int j = 1; j <=n-i; j++) {
            System.out.print(" ");
            
        }
        for (int j = 1; j <=n; j++) {
            if(i==1|| i==n|| j==1 ||j==n){
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
            
        }
        System.out.println();
        
    }
}
public static void Diamond_Printing(int n){
     for (int i = 1; i <=n; i++) {
        for (int j = 1; j <=n-i; j++) {
            System.out.print(" ");  
        }
         for (int j = 1; j <=2*i-1; j++) {
            System.out.print("*");
            
        }
        System.out.println();
    }
     for (int i = n-1; i >=1; i--) {
        for (int j = 1; j <=n-i; j++) {
            System.out.print(" ");  
        }
         for (int j = 1; j <=2*i-1; j++) {
            System.out.print("*");
            
        }
        System.out.println();
    }
}
     public static void main(String[] args) {
        // Scanner input= new Scanner(System.in);
        // System.out.println("Enter youe no: ");
        // // int i=input.nextInt();
        // int j=input.nextInt();
        hollowRectengle(4, 7);
        InvertHalfPiramid(4);
        Invert_Half_piramid(5);
        Floyed_piramid(5);
        zero_One_Trangle(5);
        Butter_Fly_pattern(5);
        Solid_RHOMBUS(5);
        Hollow_Solid_Rombus(5);
        Diamond_Printing(4);

    }
}
