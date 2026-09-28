import java.util.*;
public class BinaryToDecimal{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Binary value : ");
		int num=sc.nextInt();
		int dec=0;
		int pow=0;
		while(num>0){
			int lastdigit=num%10;
			dec=dec+(lastdigit*(int)Math.pow(2,pow));
			num=num/10;
			pow++;
		}
		System.out.println("The decimal value is : "+dec);
	}
}