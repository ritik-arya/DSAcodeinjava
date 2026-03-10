package ArrayList;

import java.util.ArrayList;

public class maxOfAL {
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(3);
        list.add(1,7);
        list.add(2);
        list.add(3);
        list.add(4);
li
System.out.println(list);
        int max=Integer.MIN_VALUE;
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i)>max){
                max=list.get(i);
            }
            
        }
        System.out.println(max);
    }
}
