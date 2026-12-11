package day9;

public class BookMyShow3 {

	public static void main(String args[])
	{   //            0                   1
		//            0 1 2 3 4 5 6 7 8 9 0 1 2 3 4
		int seats[]= {1,1,1,0,0,0,1,1,1,0,0,0,0,0,0};   //sum=10
		int friends=20;
		int index=bookMyShow(seats,friends);
		
		if(index==-1)
			System.out.println("over capacity");
			
		else if(index <= (seats.length-friends))
		{
			
			for(int k=0;k<friends;k++)
			{
			System.out.println("Seat No :"+(index+k));
			}
		}
		else
		{
			System.out.println("Not Avl");
		}
	}
	public static int bookMyShow(int seats[],int friends) {
		
		if(friends>seats.length)
			return -1;
		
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
		
		return i;	
	}
}
