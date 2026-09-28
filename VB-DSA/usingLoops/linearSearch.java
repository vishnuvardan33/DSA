import java.util.*;
public class linearSearch{
	public static void main(String[] args){
		int arr[]={1,2,2,3,4,3,5,4};
		int target=3;
		for(int num:arr){
			if(arr[num]==target){
				System.out.print("in index of :"+num);
				break;
			}
		}       
	}
}         