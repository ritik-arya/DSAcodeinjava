public class towerofHanoi {
    public static void cllTohanoi(int n ,char source ,char dest, char help){

        if (n==0) return;

        cllTohanoi(n-1, source, help, dest);
        System.out.println("disk "+n+" move to "+" source rod "+source+" dest rod "+dest+" using "+help);
        cllTohanoi(n-1, help, dest, source);
    }
    public static void main(String[] args) {
          cllTohanoi(5, 'A', 'C', 'B'); 
    }
    
}
