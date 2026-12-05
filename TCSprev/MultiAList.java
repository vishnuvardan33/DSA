import java.util.*;
public class MultiAList{
	public static void main(String args[]){
		ArrayList<ArrayList<Integer>> main=new ArrayList<>();
		ArrayList<Integer> a=new ArrayList<>();
		a.add(1);
		a.add(2);
		main.add(a);
		ArrayList<Integer> b=new ArrayList<>();
		b.add(3);
		b.add(4);
		main.add(b);
		System.out.print(main);
		System.out.println();
		for(int i=0; i<main.size(); i++){
		ArrayList<Integer> curr=main.get(i);
		for(int j=0; j<curr.size(); j++){
			System.out.print(curr.get(j)+ " ");
		}}
	}
}