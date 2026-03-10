public class fraindspairs {

    public static int friendsPairspoblem(int n) {
        if (n == 1 || n == 2) {
            return n;

        }
        // single
        int fnm1 = friendsPairspoblem(n - 1);
        // choice
        // pairs ways
        int fnm2 = friendsPairspoblem(n - 2);
        return fnm1 + (n - 1) * fnm2;
    }

    public static void main(String[] args) {
        System.out.println(friendsPairspoblem(5));
    }
}
