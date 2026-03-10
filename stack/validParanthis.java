package stack;

import java.util.Stack;

public class validParanthis {

    // not to check valid paranthisis
    public static boolean validParantisis(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            // takes a perticular charactor
            char ch = str.charAt(i);
            if (ch == '(') {
                s.push(')');
            } else if (ch == '{') {
                s.push('}');
            } else if (ch == '[') {
                s.push(']');
            } else {
                
                if (ch != s.pop()) {
                    return false;
                }
            }

        }
        if(!s.isEmpty()){
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "(){}[]";
        if(validParantisis(str)){
            System.out.println("Valid..");
        }else{
            System.out.println("Not valid");
        }
    }

}
