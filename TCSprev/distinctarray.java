import java.util.*;
public class distinctarray {
	public static boolean check(int[] arr,int n){
		for(int i=0; i<n; i++){
			for(int j=i+1; j<n; j++){
				if(arr[i]==arr[j]){
					return true;
				}
			}
		}
		return false;
	}

	public static void main(String args[]){
		int[] arr={1,2,1,3,4,5};
		int n=arr.length;
		System.out.println(check(arr,n));
	}
}
				
		