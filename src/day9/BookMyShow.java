package day9;

public class BookMyShow {

	public static void main(String[] args) {
		//counter   0
		//                      j
		//                  i
		//            0                   1   
		//            0 1 2 3 4 5 6 7 8 9 0 1 2 3 4
		int seats[]= {1,1,1,0,0,0,1,1,1,0,0,0,0,0,0};   //sum=10
		int friends=12;
		int flag=0;
		int i;
		for(i=0;i<seats.length;i++)
		{
			int counter=0;
			if(seats[i]==0)
			{
				counter++;
				for(int j=i+1;j<seats.length;j++)
				{
					if(seats[j]==0)
						counter++;
					else
					break;
				}
				
				if(counter>=friends)
				{
					flag=1;
					break;
				}
			}	
		}
		
		if(flag==1)
		{
		System.out.println("Seat No " );
		for(int k=0;k<friends;k++)
		{
		System.out.println(i+k);
		}
		}
		else
		{
			System.out.println("Not avl");
		}
		
	}

}

//seat no 9,10,11,12
