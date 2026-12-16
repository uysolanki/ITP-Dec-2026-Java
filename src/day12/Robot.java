package day12;

public class Robot {
public static void main(String[] args) {
	
//	int r=2;
//	int c=3;
	
	int r=2;
	int c=6;
	
	int dp[][]=new int[r][c];
	
	//mark 1st row with 1's
	for(int i=0; i<c;i++)
	{
			dp[0][i]=1;		
	}
	
	//mark 1st col with 1's
	for(int i=0; i<r;i++)
	{
				dp[i][0]=1;		
	}
	
	for(int i=1; i<r;i++)
	{
		for(int j=1; j<c;j++)
		{
			dp[i][j]= dp[i-1][j] + dp[i][j-1];
		}
	}
	
	System.out.println(dp[r-1][c-1]);
	
	
}
}
