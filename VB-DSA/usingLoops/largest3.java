import java.util.*;
class Binary_search1{
	public static int[] check(int[] arr){
		int n= arr.length;
		int lar=Integer.MIN_VALUE;
		int sec=Integer.MIN_VALUE;
		int third=Integer.MIN_VALUE;
		
		for(int i=0; i<arr.length; i++){
			if(arr[i]>lar){
				third=sec;
				sec=lar;
				lar=arr[i];
			}
			else if(arr[i]>sec&&arr[i]!=lar){
				third=sec;
				sec=arr[i];
			}
			else if(arr[i]>third&&arr[i]!=sec&&arr[i]!=lar){
				third=arr[i];
			}
		}
		int[] res={lar,sec,third};
		return res;
		
		
	}
	public static void main(String[] args){
		int[] arr={4,3,2,6,7,7,1,5};
		System.out.println(Arrays.toString(check(arr)));
	}
}