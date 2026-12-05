import java.util.*;
public class MultiA2{
	public static void main(String args[]){
		ArrayList<ArrayList<Integer>> main = new ArrayList<>();
		ArrayList<Integer>a=new ArrayList<>();
		ArrayList<Integer>b=new ArrayList<>();
		ArrayList<Integer>c=new ArrayList<>();

		for(int i=1; i<=5; i++){
			a.add(i*2);
			b.add(i*3);
			c.add(i*4);
		}
		main.add(a);
		main.add(b);
		main.add(c);
		for(int i=0; i<main.size(); i++){
			ArrayList<Integer>curr=main.get(i);
			for(int j=0; j<curr.size(); j++){
				System.out.print(curr.get(j));
			}System.out.println();
		}
	}
}
	
		