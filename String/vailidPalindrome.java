public class vailidPalindrome {
    public static boolean vlidatpali(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            // for the left to right
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;// ignoring Non-Alphaneumeric
            }
            // for the right to left
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;//ignoring Non-Alphaneumeric
            }
            // for the compare of left and right
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;

        }
        return true;
    }

    public static void main(String[] args) {
        // StringBuilder sb = new StringBuilder("no;,(*&&^%$#)on6");
        // String clean = sb.toString().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        // StringBuilder reversed = new StringBuilder(clean);
        // reversed.reverse();
        // System.out.println(clean);

        // if (clean.equals(reversed.toString())) {
        //     System.out.println("true");
        // } else {
        //     System.out.println("false");
        // }
        // for (int i = 0; i < clean.length()/2; i++) {
        // if(clean.charAt(i)==clean.charAt(clean.length()-1-i)){
        // System.out.println("true")

        // }
        // else{
        // System.out.println("false");
        // }

        // }
        if(vlidatpali("0p")){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }

}
