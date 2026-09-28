import java.util.*;
public class armstrong{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int temp=n;
		int count=0;
		while(temp>0){
			count++;
			temp=temp/10;
		}
		int res=0;
		temp=n;
		while(temp>0){
			int digits=temp%10;
			res=res+(int)Math.pow(digits,count);
			temp=temp/10;
		}
		
		System.out.println(count);
		System.out.println(res);
		if(res==n){
			System.out.println("armstrong");

		}else{
			System.out.println("not:");

		}
	}
}	