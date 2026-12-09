package day7;

import java.util.Scanner;

public class PrimeNumber {
public static void main(String[] args) {
	
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter a number");
	int n=sc.nextInt();
	
	int counter=0;
	int iterationCount=0;
	for(int i=1;i<=n;i++)				//n			//i         counter=0
	{		
		iterationCount++;
		if(n%i==0)									//2         1
			counter++;								//3         1
	}												//4         1

	if(counter==2)
		System.out.println("Prime");
	else
		System.out.println("Not Prime");
	System.out.println(iterationCount);
}													//5         1
}													//6	        1
													//7	        2
													