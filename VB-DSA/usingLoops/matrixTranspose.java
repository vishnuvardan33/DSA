import java.util.*;
public class matrixTranspose{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of a matrix eg:n*m enter n value : ");
		int n=sc.nextInt();
		
		System.out.println("Enter size of a matrix eg:n*m enter m value : ");
		int m=sc.nextInt();

		int matrix[][]=new int[n][m];
		System.out.println("Enter elements with size os :"+n*m);
		for(int i=0; i<n; i++){
			for(int j=0; j<m; j++){
				matrix[i][j]=sc.nextInt();
			}
		}
		
		//print matrix
		 

		for(int i=0; i<n; i++){
			for(int j=0; j<m; j++){
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();

		}

		
		//transpose matrix
		System.out.println("Transpose");

		for(int j=0; j<m; j++){
			for(int i=0; i<n; i++){
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();

		}

		
	}
}