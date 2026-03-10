public class permutation {

    public static void permu(String str, String ans){
        // base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }

        //recursive fucn dena hai  TC=> O(n*n!) 
        for (int i = 0; i < str.length(); i++) {
            char curr=str.charAt(i);
            //"abcd"=> if i select b (then also delete)"a"+"cd"
            String NewStr=str.substring(0,i)+str.substring(i+1);
            permu(NewStr, ans+curr);
            
        }
    }
    public static void main(String[] args) {
        String str="abc";
        permu(str, "");
       
    }
    
}
