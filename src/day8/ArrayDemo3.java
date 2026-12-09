package day8;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDemo3 {
public static void main(String[] args) {
	  
	int arr[]= new int[5]; 
	Scanner sc=new Scanner(System.in);
	
	for(int i=0;i<arr.length;i++)								
	{													
		System.out.println("Enter a number");
		arr[i]=sc.nextInt();
	}
	
	System.out.println(Arrays.toString(arr));  
	
	System.out.println("Odd Numbers");
	for(int i=0;i<arr.length;i++)								
	{
		if(arr[i]%2==1)
			System.out.println(arr[i]);
	}
	
	//sum of digits of each number
	//123  456 787 239 287
	//6    14  22  14  17
	
	//use function
}
}
