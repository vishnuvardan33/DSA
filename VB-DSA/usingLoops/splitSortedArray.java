import java.util.*;
public class splitSortedArray {
	public static void main(String[] args){
		int arr[]={1,2,3,4,5,6};
		int m=arr.length/2;
		for(int i=0; i<m; i++){
			System.out.print(arr[i]+" ");
		}  
		System.out.println();

		for(int i=m; i<arr.length; i++){
			System.out.print(arr[i]+" ");
		}       
	}
}         