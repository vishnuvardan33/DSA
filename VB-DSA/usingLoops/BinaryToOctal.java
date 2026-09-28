import java.util.*;

public class BinaryToOctal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a binary value:");
        int num = sc.nextInt();

        System.out.println("The octal value is: " + convert(num));
    }

    static int convert(int num) {
        int dec = BtoD(num);
        int octal = DtoO(dec);
        return octal;
    }

    public static int BtoD(int num) {
        int dec = 0;
        int pow = 0;

        while (num > 0) {
            int lastdigit = num % 10;

            dec = dec + (lastdigit * (int)Math.pow(2, pow));

            num = num / 10;
            pow++;
        }

        return dec;
    }

    public static int DtoO(int dec) {
        int octal = 0;
        int place = 1;

        while (dec > 0) {
            int remainder = dec % 8;

            octal = octal + remainder * place;

            dec = dec / 8;
            place = place * 10;
        }

        return octal;
    }
}