package day12;

public class Robot2 {
public static void main(String[] args) {
	
//	int r=2;
//	int c=3;
	
//     int prices[][]= {
//    		 {0,10,5},
//    		 {8,15,0}
//     };
     
     int prices[][]= {
    		 {0,10,5,6,9,12},
    		 {8,15,0,15,4,8}
     };
     
 	int r=prices.length;
 	int c=prices[0].length;
	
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
	
	System.out.println("number of paths" +dp[r-1][c-1]);
	
	
	
	int expense[][]=new int[r][c];
	expense[0][0]=0;
	
	//1st row expense
	for(int i=1; i<c;i++)
	{
		expense[0][i]=prices[0][i]+prices[0][i-1];		
	}
	
	//1st col expense
	for(int i=1; i<r;i++)
	{
		expense[i][0]=prices[i][0]+prices[i-1][0];		
	}
	
	for(int i=1; i<r;i++)
	{
		for(int j=1; j<c;j++)
		{
			expense[i][j]= prices[i][j]+Math.min( expense[i-1][j] , expense[i][j-1]);
		}
	}
	
	
	System.out.println("Min price : " +expense[r-1][c-1]);
}
}
