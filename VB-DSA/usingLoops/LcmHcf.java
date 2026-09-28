import java.util.*;
public class LcmHcf{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A,B values :");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int x=a;
		int y=b;
		w
		while(y!=0){
			int temp=y;
			y=x%y;
			x=temp;
		}
		int hcf=x;

		int lcm=(a/hcf)*b;

		System.out.println("The HCF of "+a+","+b+" is :"+hcf);
		System.out.println("The lcm of "+a+","+b+" is :"+lcm);
	}
}
