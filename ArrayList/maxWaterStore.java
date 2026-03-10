package ArrayList;

import java.util.ArrayList;

public class maxWaterStore {

    // public static int StoreWater(ArrayList<Integer> heigth) {
    //     int maxWater = 0;

    //     for (int i = 0; i < heigth.size(); i++) {

    //         for (int j = i + 1; j < heigth.size(); j++) {

    //             int hight = Math.min(heigth.get(i), heigth.get(j));
    //             int width = j - i;
    //             int totalWater = hight * width;
    //             maxWater = Math.max(totalWater, maxWater);

    //         }

    //     }
    //     return maxWater;
    // }
    // Time complexity is    O(n^2);

    // by 2 pointer  approch 
public static int storeWater(ArrayList<Integer>height){

    int maxWater=0;
    // two pointer variable
    int il=0;
    int jr=height.size()-1;

    while(il<jr){
        int minHeight=Math.min(height.get(il),height.get(jr));
        int width=jr-il;
        int totalWater=minHeight*width;
       maxWater=Math.max(maxWater, totalWater);
       if(il<jr){
        il++;
       }else{
        jr--;
       }
    }
    return maxWater;
}

// time Coplexty O(n)

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);

        System.out.println(storeWater(list));


    }

}
