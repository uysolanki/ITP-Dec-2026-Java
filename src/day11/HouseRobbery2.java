package day11;

import java.util.Scanner;

public class HouseRobbery2 {

	public static void main(String[] args) {
		//                    i
		//             0  1 2 3
		int houses[]= new int[4];
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the house amounts");
		
		for(int i=0;i<houses.length;i++)
		{
			houses[i]=sc.nextInt();
		}
		
		int dp[]=new int[houses.length];		//   	0	1	2	3	
												//      8  14   14  17
		dp[0]=houses[0];
		dp[1]=Math.max(houses[0],houses[1]);
		
		
		for(int i=2;i<houses.length;i++)
		{
			int take= houses[i]+dp[i-2];   //17
			int leave = dp[i-1];           //14
			
			dp[i]=Math.max(take, leave);
		}

		
		System.out.println("Amount is " +dp[dp.length-1]);
	}

}
