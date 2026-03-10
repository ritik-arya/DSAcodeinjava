package stack;

import java.util.Stack;

public class usingFWork {
    public static void main(String[] args) {
        Stack s=new Stack<>();
        s.push(4);
        s.push(5);
        s.push(8);
        s.push(9);
       
       while(!s.isEmpty()){
        System.out.println(s.peek());
        s.pop();
       }
      
    }
    
}
