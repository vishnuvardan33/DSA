import java.util.*;
public class countdigit{
	public static void main(String[] args){
		int count=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an integer :");
		int n=sc.nextInt();
		while(n>0){
			int digit=n%10;
			count=count+1;
			n=n/10;
		}
		System.out.println(count);
	}
}