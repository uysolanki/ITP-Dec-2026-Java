package day9;

public class BookMyShow4 {

	public static void main(String args[])
	{   //                  i                   1
		//            0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5
		//int seats[]= {0,0,1,0,0,0,1,1,1,0,0,0,0,0,0,0};   //sum=10
		//			  i	
		//            0 1 2 3 4
		int seats[]= {1,1,0,0,1};
		//int seats[]= {}; 
		//int seats[]=null;
		//int seats[]= {1,1,1,1,1,1,1};
		int friends=2;
		int index=bookMyShow(seats,friends);
		
		if(index==-1)
			System.out.println("Not Avl");
			
		else 
		{
			for(int k=1;k<=friends;k++)
			{
			System.out.println("Seat No :"+(index+k));
			}
		}
		
	}
	public static int bookMyShow(int seats[],int friends) {
		
		if(friends<0 || seats==null || seats.length==0  || friends>seats.length )
			return -1;
		
		int sum=0;
		for(int s:seats)
			sum+=s;
		
		
		if(sum==seats.length)
			return -1;
		                                                                    //              j
																			//		      i	
																		//            0 1 2 3 4
																	//	int seats[]= {1,1,0,1,1};        counter=0
		System.out.println("qwe");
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
					{
						counter++;
							if(counter==friends)
								return i;
					}
					else
					{
						break;
					}
				}
			}	
		}
		return -1;	
	}
}

//Option A
// if(a==10 && b==20  && c==30)
//{
//}

//Option B
//if(c==30 && b==20  && a==10)
//{
//}

//Option C
//if(b==20 && c==30 &&  a==10)
//{
//}