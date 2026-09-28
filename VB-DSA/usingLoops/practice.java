
public class practice {

    public static int funcNcr(int n, int r) {
        int res = 1;
        for (int i = 1; i < r; i++) {
            res = res * (n - i) / i;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(funcNcr(5, 3));
    }
}
