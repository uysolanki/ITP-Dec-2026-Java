package day13;

public class MaxSumOfConsecutiveNumbers {
public static void main(String[] args) {				
	                                                    	   // max=-2,1,4,5,6
														        //                   i
	//int arr[]= {3,4,-1,5,2,1,-4,6,-2,-7};	                    // 0    1   2   3    4   5   6   7   8
	int arr[]= {-2,1,-3,4,-1,2,1,-5,4};							//-2,	1,	-3,	4,	-1,	2,	1,	-5,	4
		int max=arr[0];											//-2    1   -2  4    3  5   6    1  5				
	   
	
	int dp[]=new int[arr.length];
	dp[0]=arr[0];
	for(int i=1;i<arr.length;i++)
	{
		dp[i]=Math.max(arr[i], arr[i]+dp[i-1]);          //Max(-3,-2)
		max=Math.max(max, dp[i]);
	}
	
	System.out.println(max);
}
}
//ans =6
//[4,-1,2,1]