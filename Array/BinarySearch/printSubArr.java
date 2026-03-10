package BinarySearch;

public class printSubArr {

    public static void SubAttay(int arr[]){
        int tSub=0;
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
          for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int sum =0;
               System.out.print("[");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]+" ");
                  sum=sum+arr[k];
                   
                  if(sum>max){
                    max=sum;
                  }
                  if(sum<min){
                    min=sum;
                  }
                }
                 tSub=tSub+1;
                   System.out.print("] ");
                   System.out.print ("sum   ->  "+sum+"   ");
                
            }
           System.out.println(); 
        }
        System.out.println(" Max is : "+max);
        System.out.println(" Min is  : "+min);
        System.out.println(tSub);
    }
    public static void main(String[] args) {
        int arr[] = { 4, 6, 8, 10, 12 };
        SubAttay(arr);
    }
    
}
