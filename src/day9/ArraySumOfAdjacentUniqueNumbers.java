package day9;

public class ArraySumOfAdjacentUniqueNumbers {

	public static void main(String[] args) {
		int arr[]= {1,3,7,3,4,5,8,6};   //sum=10
		int sum=10;  	//3,7
		                //7,3
		                //5,5
		
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]+arr[i+1]==sum && arr[i]!=arr[i+1])
			{
				System.out.println(arr[i]+", "+arr[i+1]);
			}
		}
		
		

	}

}
