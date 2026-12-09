package day7;

import java.util.Scanner;

public class PrimeNumberBetween1To103 {
public static void main(String[] args) {
	
	
	for(int n=1;n<=100;n++)
	{
		if(checkPrime(n))
			System.out.println(n);
	
	}
}	

public static boolean checkPrime(int n)
{
	for(int i=2;i<=Math.sqrt(n);i++)				
	{						
		if(n%i==0)								
			{
			return false;
			}
	}												
		return true;
	
}
}													