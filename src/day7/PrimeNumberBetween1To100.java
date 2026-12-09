package day7;

import java.util.Scanner;

public class PrimeNumberBetween1To100 {
public static void main(String[] args) {
	
	
	for(int n=1;n<=100;n++)
	{
	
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
		System.out.println(n+" Prime");
	else
		System.out.println(n+" Not Prime");
	
	}
}													//5         3
}													//6	        3
													//7	        3
													//8         4