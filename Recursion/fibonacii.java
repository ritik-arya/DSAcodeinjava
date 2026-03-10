class  fibonacii{ public static int fabinacii(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        int fib1 = fabinacii(n - 1);
        int fib2 = fabinacii(n - 2);
        
        return fib1 + fib2;
    }

    public static void printFabunacii(int a, int b, int n) {
        if (n == 0)
            return;
        int c = a + b;
        System.out.print(c + " ");
        printFabunacii(b, c, n - 1);
    }
    public static void main(String[] args) {
         System.out.println( fabinacii(13));
          // int n=10;
        // int a=0;
        // int b=1;
        // System.out.print(a+" "+b+" ");
        // printFabunacii(a, b, n-2);
    }
}