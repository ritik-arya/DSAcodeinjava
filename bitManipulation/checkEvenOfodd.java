public class checkEvenOfodd {
    public static void EvenOdd(int n) {
        int bit = 1;
        if ((n & bit) == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }

    }

    public static void getBit(int n, int i) {
        if ((n & (1 << i)) == 0) {
            System.out.println("bit is:  0");
        } else {
            System.out.println("Bit is : 1");
        }

    }

    public static int setBit(int n, int i) {
        int bitmaks = (1 << i);
        return n | bitmaks;
    }

    public static int clearBit(int n, int i) {
        int bitmaks = ~(1 << i);
        return n & bitmaks;
    }

    public static int Updatebit(int n, int i, int bit) {
        n = clearBit(n, i);
        int bitmaks = (bit << i);
        return n | bitmaks;
    }

    public static int cleraLastBit(int n, int i) {
        int bitmaks = (~0) << i;
        return n & bitmaks;
    }

    public static int clearRangeOFbit(int n, int i, int j) {
        int a = (~0) << (j + 1);
        int b = (1 << i) - 1;
        int bitmaks = a | b;
        return n & bitmaks;
    }

    public static boolean isPower(int n) {
         
        return  ((n & (n - 1)) == 0);
    }
    public static int countSet(int n){
        int count=0;
        int bitmaks=1;
        while(n>0){
            if((n&bitmaks)==1){//check LSB(least significant bit)
                count++;
            }
            n=(n>>1);
        }
        return count;
    }

    public static void main(String[] args) {
        // getBit(4, 2);
        // System.out.println(setBit(10, 2));
        // System.out.println( clearBit(10, 1));
        // System.out.println( Updatebit(10, 2, 1));
        // System.out.println( cleraLastBit(15,2));
        // System.out.println( clearRangeOFbit(1000, 3, 7));
        int n = 16;
        // if (isPower(n)) {
        //     System.out.println("this is power of 2 ---");
        // }else{
        //     System.out.println("Not power of 2 ---");
        // }
        System.out.println(countSet(n));

    }

}
