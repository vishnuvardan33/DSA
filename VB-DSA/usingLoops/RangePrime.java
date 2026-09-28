import java.util.*;
public class RangePrime{
	public static boolean check(int n){
		if(n<2){
			return false;
		}
		for(int i=2; i<=Math.sqrt(n); i++){
			if(n%i==0){
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter two ranges from and to:");
		int F=sc.nextInt();
		int L=sc.nextInt();
		for(int i=F; i<=L; i++){
			if(check(i)){
				System.out.print(i+" ");
			}
		}
	}
}