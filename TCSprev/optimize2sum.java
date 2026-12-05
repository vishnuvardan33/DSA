import java.util.*;
public class optimize2sum {
	public static void main(String args[]){
		int[] arr={2,8,7,5,2,3};
		int target=9;
		HashMap<Integer,Integer> map=new HashMap<>();

		for(int i=0; i<arr.length; i++){
			int num=target-arr[i];
			if(map.containsKey(num)){
				System.out.println("["+map.get(num)+","+i+"]");
				return;
			}
			map.put(arr[i],i);
		}
	}
}
			