package day8;

import java.util.Arrays;

public class ArrayDemo {
public static void main(String[] args) {
	    //      0  1  2  3  4
	int arr[]= {10,20,30,40,50};   //Declaration  + Initiailise  hard coded value
	boolean arr1[]= {true,false,true,true,true};
	System.out.println(arr);  //[10,20,30,40,50]
	System.out.println(Arrays.toString(arr1));
	System.out.println(Arrays.toString(arr));  //[10,20,30,40,50]
	arr[4]=60;  //IndexOutOfBoundsException
	System.out.println(Arrays.toString(arr));  //[10,20,30,40,60]
	System.out.println(arr.length);
	
	
	//display array
	//traditional for loop
	
	System.out.print("[");
	for(int i=0;i<5;i++)
	{
		if(i!=arr.length-1)
		System.out.print(arr1[i]+", "); 
		else
		System.out.print(arr1[i]);
	}
	System.out.print("]");
	System.out.println();
	//for each loop
		for(int number:arr)
			System.out.print(number+"\t");
}
}

//length()   -> size of string
//length     -> size of Array
