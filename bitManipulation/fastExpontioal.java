public class fastExpontioal {
    public static int fastEx(int a, int n){
        int ans=1;
        while(n>0){
            if((n&1)!=0){// it excute only for the 1 num
                ans=ans*a;
            }
            a=a*a;
            n=n>>1;
        }
        return ans;
    }
    public static long modExp(long a, long b, long m) {
    long result = 1;
    a = a % m;

    while (b > 0) {

        // If power is odd, multiply result with a
        if ((b & 1) == 1) {
            result = (result * a) % m;
        }

        // Square the base
        a = (a * a) % m;

        // Divide power by 2
        b >>= 1;
    }

    return result;
}
public static void convetUpprToLoverCase(){
     for (char i = 0; i <=256; i++) {
        System.out.println((char)(i)+" -> "+(int)(i)+"  ");
     }
}
    public static void main(String[] args) {
        // System.out.println(fastEx(3,5));
        // int a=5;
        // a<<=1;
        // System.out.println(a);
        // System.out.println( modExp(10, 5, 7));
        convetUpprToLoverCase();
    }
    
}
