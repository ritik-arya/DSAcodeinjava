package ArrayList;

import java.util.ArrayList;

public class monotonicPro {

    public static boolean monotonic(ArrayList<Integer> list) {
        if (list.get(0) > list.get(1)) {
            int i = 0;
            int rslt=1;
            while (i < list.size() - 1) {
                if (list.get(i) >= list.get(i + 1)) {
                     rslt++;
                }
                i++;
            }
            if(rslt==list.size()){
                return true;
            }
        }else{
           int i = 0;
            int rslt=1;
            while (i < list.size() - 1) {
                if (list.get(i) <= list.get(i + 1)) {
                     rslt++;
                }
                i++;
            }
            if(rslt==list.size()){
                return true;
            } 
        }
        return false;

    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(6);
        list.add(5);
        list.add(4);
        list.add(4);
       System.out.println(monotonic(list)); 
    }

}
