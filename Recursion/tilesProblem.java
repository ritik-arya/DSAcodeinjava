public class tilesProblem {
    public static int tilesProblems(int n){
    // base case
    if(n==0 ||n==1){
        return 1;
    }
        //ckeck choice
        //verically
        int fun1=tilesProblems(n-1);
        //horizentally
        int fun2=tilesProblems(n-2);
           // kaam
        int totalways=fun1+fun2;
        return totalways;
    }
    public static void main(String[] args) {
        System.out.println(tilesProblems(7));
    }
    
}
