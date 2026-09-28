
import java.util.Scanner;

public class PascalTriangleType3 {

    public static int generatePascalTriangle(int n) {
        int ans = 1;
        System.out.print(ans + " ");
        for (int i = 1; i < n; i++) {
            ans = ans * (n - i) / i;
            System.out.print(ans + " ");
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n for Pascal's Triangle: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            generatePascalTriangle(i + 1);
            System.out.println();
        }
        System.out.println();
    }
}
