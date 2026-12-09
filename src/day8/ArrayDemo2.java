package day8;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDemo2 {
public static void main(String[] args) {
	  
	int arr[]= new int[10];  //array declare   //[0,0,0,0,0] [0.0,0.0,0.0,0.0,0.0] [false,false,false,false,false]
	
	System.out.println(Arrays.toString(arr));
	
	//programmer is initialising the array
	arr[0]=10;
	arr[1]=20;
	arr[2]=30;
	arr[3]=40;
	arr[4]=50;
	System.out.println(Arrays.toString(arr));
	//user  is initialising the array
	Scanner sc=new Scanner(System.in);
	
	for(int i=0;i<arr.length;i++)								//i
	{													//0
		System.out.println("Enter a number");
		arr[i]=sc.nextInt();
	}
	
	System.out.println(Arrays.toString(arr));  //
}
}

//[1,2,3,4,5]
