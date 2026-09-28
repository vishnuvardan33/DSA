import java.util.*;
public class InserteleArray{
	public static void main(String[] args){
		int arr[] = new int[5];

        	arr[0] = 1;
        	arr[1] = 2;
        	arr[2] = 3;
        	arr[3] = 4;

        	int n = 4;
		for(int i=0; i<arr.length; i++){
			System.out.print(arr[i]+" ");
		}

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value to insert array : ");
		int value=sc.nextInt();
		System.out.println("Enter value to insert array position : ");
		int pos=sc.nextInt();
		
		for(int i=n; i>pos; i--){
			arr[i]=arr[i-1];
		}
		arr[pos]=value;
		n++;
		


		for(int i=0; i<arr.length; i++){
			System.out.print(arr[i]);
		}

						
	}
}

			
		
		