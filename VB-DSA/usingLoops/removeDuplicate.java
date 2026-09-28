import java.util.*;
public class removeDuplicate{
	public static void main(String[] args){
		int arr[]={1,2,2,3,4,3,5,4};
		
		HashSet<Integer> set=new HashSet<>();
		for(int num:arr){
			set.add(num);
			
		}       
		System.out.print(set);
	}
}         