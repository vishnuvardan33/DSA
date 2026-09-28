import java.util.*;
class reprting{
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
	public static void main(String[] args){
		int[] arr={4,3,2,6,7,7,1,5};
		System.out.println((check(arr)));
	}
}