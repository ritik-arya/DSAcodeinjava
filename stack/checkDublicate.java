package stack;

import java.util.Stack;

public class checkDublicate {

    public static boolean checkDublicat(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == ')') {
                int count = 0;
                while (s.pop() != '(') {
                    count++;
                }
                if (count < 1) {
                    return true;// dublicate rahega to pata chal jayega
                }
            } else {
                s.push(ch);
            }

        }
        if (s.isEmpty()) {
            return false;
        }
        return false;
    }

    public static void main(String[] args) {
        String str = "((a+b)";
        System.out.println(checkDublicat(str));
    }

}
