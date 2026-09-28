public class slidingWindow{
	public static void main(String[] args){
		int[] arr={2,5,1,10,10};
		int k=14;
		int n=arr.length;
		int l=0,r=0,sum=0,maxSum=0;
		while(r<n){
			sum=sum+arr[r];
			while(sum>k){
				sum=sum-arr[l];
				l=l+1;
			}
			if(sum<=k){
				maxSum=Math.max(maxSum,sum);
			}
			r=r+1;
		}
		System.out.print(maxSum);
	}
}