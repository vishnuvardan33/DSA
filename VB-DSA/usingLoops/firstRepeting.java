import java.util.*;
class firstRepeting{
	public static int check(int[] arr){
		int ans=-1;
		HashMap<Integer,Integer>m =new HashMap<>();
		for(int i=0; i<arr.length; i++){
			m.put(arr[i], m.getOrDefault(arr[i],0)+1);
		}
		for(int i=0; i<arr.length; i++){
			if(m.get(arr[i])>1){
				ans=i;
				break;
			}
		}
		return ans;
	
		
	}
	public static void main(String[] args){
		int[] arr={4,3,2,6,7,7,1,5};
		System.out.println(check(arr));
	}
}