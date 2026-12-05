import java.util.*;
public class twosum {
	public static boolean check(int[] arr,int target){
		for(int i=0; i<arr.length; i++){
			for(int j=i+1; j<arr.length; j++){
				if(arr[i]+arr[j]==target){
					System.out.println(i+" "+j);
					return true;
				}
			}
		}
		return false;
	}
	public static void main(String args[]){
		int[] arr={7,3,5,1,2,8};
		int target=9;
		System.out.println(check(arr,target));
	}
}
			