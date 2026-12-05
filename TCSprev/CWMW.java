import java.util.*;
public class CWMW {
	public static int mostWater(ArrayList<Integer>list){
		int mwater=0;
		for(int i=0; i<list.size(); i++){
			for(int j=i+1; j<list.size(); j++){
				int ht=Math.min(list.get(i),list.get(j));
				int wd=j-i;
				int currW=ht*wd;
				 mwater=Math.max(mwater,currW);
			}
		}
		return mwater;
	}
	public static void main(String args[]){
		ArrayList<Integer>list=new ArrayList<>();
		list.add(1);
		list.add(8);
		list.add(6);
		list.add(2);
		list.add(5);
		list.add(4);
		list.add(8);
		list.add(3);
		list.add(7);
		System.out.print(mostWater(list));
	}	
}