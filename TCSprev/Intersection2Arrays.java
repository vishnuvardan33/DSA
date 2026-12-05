import java.util.*;
class Intersection2Arrays {
	public static void main(String args[]){
		int[] nums1={4,9,3,4};
		int[] nums2={2,3,4,9,3};
		HashSet<Integer> set=new HashSet<>();
		for(int n:nums1) set.add(n);
		HashSet<Integer> res=new HashSet<>();
		for(int n:nums2){
			if(set.contains(n)){
				res.add(n);
			}
		}
		System.out.println(res);
	}
}