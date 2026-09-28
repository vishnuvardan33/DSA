import java.util.*;
class Binary_search1{
	public static int search(int[] arr,int x){
		int n= arr.length;
		int high = n-1;
		int low=0;

		while(low<=high){
			int mid=low+(high-low)/2;
			if(arr[mid]==x){
				return mid;
			}
			else if(arr[mid]<x){
				low=mid+1;
			}
			else{
				high=mid-1;
			}
		}
		return -1;
	}
	public static void main(String[] args){
		int[] arr={4,3,2,6,7,1,5};
		int x=2;
		Arrays.sort(arr);
		System.out.println(search(arr,x));
	}
}