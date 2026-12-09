package day7;

import java.util.Scanner;

public class PrimeNumber3 {
public static void main(String[] args) {
	
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter a number");
	int n=sc.nextInt();
	
	int counter=0;
	int iterationCount=0;
	for(int i=1;i<=n/2;i++)				
	{	
		iterationCount++;							
		if(n%i==0)								
			counter++;								
		if(counter>2)
			break;
	}												

	if(counter==2)
		System.out.println("Prime");
	else
		System.out.println("Not Prime");
	
	System.out.println(iterationCount);
}													//5         3
}													//6	        3
													//7	        3
													//8         4