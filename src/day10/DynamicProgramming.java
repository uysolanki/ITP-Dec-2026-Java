package day10;

public class DynamicProgramming {

	public static void main(String[] args) {
		
		int stairs=4;
		
		int dp[]=new int[stairs+1];
		
		dp[1]=1;
		dp[2]=2;
		
		for(int i=3;i<=stairs;i++)
		{
			dp[i]=dp[i-1] + dp[i-2];
		}
		
		System.out.println(dp[dp.length-1]);
		
	}
}
