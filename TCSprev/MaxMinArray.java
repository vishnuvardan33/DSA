import java.util.*;
class MaxMinArray {
	public static void main(String args[]){
		int[] arr={3,1,5,9,8,2};
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		for(int n:arr){
			if(n>max){
				max=n;
			}
			if(n<min){
				min=n;
			}
		}
		System.out.println("max number = "+max+" , min number = "+min);
	}
}