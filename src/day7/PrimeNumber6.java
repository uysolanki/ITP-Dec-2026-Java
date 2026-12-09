package day7;

import java.util.Scanner;

public class PrimeNumber6 {
public static void main(String[] args) {
	
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter a number");
	int n=sc.nextInt();
	
	int flag=0;
	int iterationCount=0;
	for(int i=2;i<=Math.sqrt(n);i++)				
	{	
		iterationCount++;							
		if(n%i==0)								
			{
			flag=1;
			break;
			}
	}												

	if(flag==0)
		System.out.println("Prime");
	else
		System.out.println("Not Prime");
	
	System.out.println(iterationCount);
}													//5         3
}													//6	        3
													//7	        3
													//8         4