import java.util.*;
public class deleteArray{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		int arr[] = new int[5];

        	arr[0] = 1;
        	arr[1] = 2;
        	arr[2] = 3;
        	arr[3] = 4;

        				//deleting position
		System.out.println("Enter position to delete array position : ");
		int delPos=sc.nextInt();
		for(int i=delPos; i<arr.length-1; i++){
			arr[i]=arr[i+1];
			
		}

		for(int i=0; i<arr.length; i++){
			System.out.print(arr[i]);
		}

						
	}
}

			
		
		