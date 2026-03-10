public class ArrayInput {
    public static void arrayChange(int arr[],int copy){
        copy=10;
       for (int i = 0; i < arr.length; i++) {
        arr[i]=arr[i]+1;
       }
    }
    public static void main(String[] args) {
        int copy=5;
        int arr[]=new int[3];
        arr[0]=1;
        arr[1]=2;
        arr[2]=3;
        arrayChange(arr,copy);
        System.out.println(copy);// pass by copy Not change value
      for (int i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);// pass by refference change value
      }

    }
    
}
