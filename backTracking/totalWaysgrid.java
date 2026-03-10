public class totalWaysgrid {

    public static int waysOfGrid(int i,int j, int n, int m){
        // base case
        if(i==n-1 && j==m-1 ){
            return 1;
        }else if(n==i || m==j){
            return 0;
        }


        // recursive function
        // down side
        int w1=waysOfGrid(i, j+1, n, m);
        //right side
        int w2=waysOfGrid(i+1, j, n, m);
        return  w1+w2;
    }
    public static int fact(int n){
        if(n==1){
            return 1;
        }
        return n*fact(n-1);
    }
    // math trick for calculating all ways

    public static int totalWays(int n,int m){
        int total=fact((n-1)+(m-1))/(fact(n-1)*fact(m-1));
        return total; 
    }
    public static void main(String[] args) {
        // System.out.println(waysOfGrid(0, 0, 3, 3));
        System.out.println(totalWays(3, 3));
    }
    
}
