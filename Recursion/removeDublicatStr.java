public class removeDublicatStr {
    public static  void removeDublicate(String str ,int idx , StringBuilder newStr, boolean map[]){
        if(idx==str.length()-1){
            System.out.println(newStr);
            return;
        }
        char curr=str.charAt(idx);
        if( map[curr-'a']==true){
            removeDublicate(str, idx+1, newStr, map);
        }else{
            map[curr-'a']=true;
            removeDublicate(str, idx+1, newStr.append(curr), map);
        }
    }
    public static void main(String[] args) {
        String str="ritikkumararya";
        removeDublicate(str, 0, new StringBuilder(""), new boolean[26]);
    }
    
}
