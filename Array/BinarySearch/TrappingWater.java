package BinarySearch;

public class TrappingWater {
    public static void trapWater(int height[]) {
        int n = height.length;
        int Pmaxleft[] = new int[n];
        // left maximum boundary
        Pmaxleft[0] = height[0];
        for (int i = 1; i < n; i++) {
            Pmaxleft[i] = Math.max(Pmaxleft[i - 1], height[i]);
        }
        // Right maimum boundari
        int SmaxRight[] = new int[n];
        SmaxRight[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            SmaxRight[i] = Math.max(SmaxRight[i + 1], height[i]);
        }

        // trap water
        int trapwater = 0;
        for (int i = 0; i < n; i++) {
            int water = Math.min(Pmaxleft[i], SmaxRight[i]) - height[i];
            trapwater = trapwater + water;
        }
        System.out.println(" tatal water is: "+trapwater);

    }

    public static void main(String[] args) {
        int height[]={4,2,0,6,3,2,5};
        trapWater(height);

    }

}
