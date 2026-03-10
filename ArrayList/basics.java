package ArrayList;

import java.util.ArrayList;

public class basics {
    public static void main(String[] args) {
        ArrayList<Integer>list= new ArrayList<>();
        list.add(3);
        list.add(1,7);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);
        System.out.println(list.get(3));
        System.out.println(list.remove(4));
        
        System.out.println(list.contains(3));

    }
    
}
