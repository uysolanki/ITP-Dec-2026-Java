package day13;

public class LinearSearchDemo {

	public static void main(String[] args) {
		int arr[]= {10,20,1,2,3};
		int search=12;
		int flag=0;  //not found
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==search)
			{
				flag=1;
				break;
			}	
		}

		if(flag==1)
		{
				System.out.println("Found");
		}
		else
		{
			System.out.println("Not Found");
		}
	}
}
