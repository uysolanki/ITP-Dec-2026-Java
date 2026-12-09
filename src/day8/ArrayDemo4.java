package day8;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDemo4 {
public static void main(String[] args) {
	  
	int arr[]= new int[5]; 
	Scanner sc=new Scanner(System.in);
	
	for(int i=0;i<arr.length;i++)								
	{													
		System.out.println("Enter a number");
		arr[i]=sc.nextInt();
	}
	
	System.out.println(Arrays.toString(arr));  
	
	for(int n:arr)
	{
		System.out.println(sumOfDigit(n));
	}
	
}

public static int sumOfDigit(int n)
{
	int sum=0;
	while(n>0)
	{
		int r=n%10;
		sum+=r;
		n=n/10;
	}
	
	return sum;
}
}
