import java.util.*;
public class LargestArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length of the array");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter elements into the array with the length of "+n);
		for(int i=0; i<n; i++){
			arr[i]=sc.nextInt();
		}
		int largest=Integer.MIN_VALUE;
		int smallest=Integer.MAX_VALUE;
		
		for(int i=0; i<n; i++){
			if(largest<arr[i]){
				largest=arr[i];
			}
			if(smallest>arr[i]){
				smallest=arr[i];
			}
		}
		System.out.println("Largest of a num is :"+largest+" , Smallest of a num is :"+smallest);
	}
}

			
		
		