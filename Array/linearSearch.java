public class linearSearch {
    public static int linearSearch(int arr[], int key){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==key){
                return i;
            }
            
        }
        return -1;
    }
    public static int linearSearch(String str[], String key){
        for (int i = 0; i < str.length; i++) {
            if(str[i]==key){
                return i;
            }
            
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10,12,14,16,18,20};
        String str[]={"ritik","kumar","arya","rahul"};
        int index=linearSearch(str, "rahul");
         if(index==-1){
            System.out.println("element is not found");
         }
         else{
            System.out.println("Element is found  "+index);
         }
    }
    
}
