import java.util.*;
class missing{
	public static int check(int[] arr){
		int candi=0;
		int count=0;
		for(int i=0; i<arr.length; i++){
			if(count==0){
				candi=arr[i];
				count=1;
			}
			else if(arr[i]==candi){
				count++;
			}else{
				count--;
			}
		}
		return candi;
			
		
	}
	public static int mis(int[] arr){
		int n=arr.length;
		int re=check(arr);
		int count=0;
		int expected=n*(n+1)/2;
		for(int i=0; i<n; i++){
			count=count+arr[i];
		}
		int actual=count-re;
		int ans=expected-actual;
		return ans;
	}
		
	public static void main(String[] args){
		int[] arr={3,1,3};
		System.out.println("repeating value is :"+check(arr));
		System.out.println("missing value is :"+mis(arr));
	}
}