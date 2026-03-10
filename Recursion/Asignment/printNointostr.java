package Asignment;

public class printNointostr {
   static  String arr[]={"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
    public static void printNotoStr ( int n){
        if(n==0){
         return;
        }//base case
     
         int num=n%10;
         
        printNotoStr(n/10);
        System.out.print(arr[num]+" ");
    

    }
    public static void main(String[] args) {
         
        
    }
    
}
