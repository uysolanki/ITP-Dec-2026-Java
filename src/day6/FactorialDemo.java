package day6;

public class FactorialDemo {

	public static void main(String[] args) {
		int ans=factorial(6);
		System.out.println(ans);

	}

	private static int factorial(int n) {
		
		int fact=1;											//fact			i
		for(int i=n;i>=1;i--)								//1				5
		{													//5				4
			fact=fact*i;									//20			3
		}													//60			2
	return fact;
	}														//120			1														//120			0
}


//5! = 5 x 4 x 3 x 2 x 1
//0 1 1 2 3 5 8 13 21 34....
//enter length = 10