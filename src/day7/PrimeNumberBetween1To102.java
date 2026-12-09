package day7;

import java.util.Scanner;

public class PrimeNumberBetween1To102 {
public static void main(String[] args) {
	
	
	for(int n=1;n<=100;n++)
	{
	
		if(checkPrime(n))
			System.out.println(n);
	
	}
}	

public static boolean checkPrime(int n)
{
	int flag=0;
	for(int i=2;i<=Math.sqrt(n);i++)				
	{						
		if(n%i==0)								
			{
			flag=1;
			break;
			}
	}												

	if(flag==0)
		return true;
	else
		return false;
}
}													