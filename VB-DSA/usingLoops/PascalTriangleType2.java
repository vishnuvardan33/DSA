
import java.util.Scanner;

public class PascalTriangleType2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ans = 1;

        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.println(ans);
        for (int i = 1; i < n; i++) {
            ans = ans * (n - i) / i;
            System.out.println(ans);
        }
    }
}
