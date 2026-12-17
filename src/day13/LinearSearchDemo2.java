package day13;

public class LinearSearchDemo2 {

	public static void main(String[] args) {
		int arr[]= {10,20,1,2,3};
		int search=1;
		int i;
		for(i=0;i<arr.length;i++)
		{
			if(arr[i]==search)
				break;
			
		}

		if(i==arr.length)
		{
				System.out.println("Not Found");
		}
		else
		{
			System.out.println("Found");
		}
	}
}
