public class subsetsOfStr {
    public static void subsets(String str, StringBuilder ans, int i) {
        // base case
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(ans);
            }
            return;
        }

        // recursive
        // yes
        subsets(str, ans.append(str.charAt(i)), i + 1);
        ans.deleteCharAt(ans.length()-1);
        // No
        subsets(str, ans, i + 1);
    }

    public static void main(String[] args) {
        String str = "abc";
        subsets(str, new StringBuilder(""), 0);
    }

}
