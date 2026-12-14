package day10;

public class SuperMario3 {
	
	public static void main(String[] args) {
		//int clouds[]= {0,0};
		int clouds[]= {0,0,1,0,0,0,0};
		int minJumps=playGame(clouds);
		System.out.println(minJumps);
	}

	public static int playGame(int clouds[] ) {
		 
//                   p
		//int clouds[]= {0,0,1,0,0,0,0};
//		int clouds[]= {0,0,1,0,0,0};
//		int clouds[]= {0};
		
		int jumpCounter=0; //1,2,3,4
		
		int position=0;
		while(position<clouds.length-1)
		{
			if(position+2 <clouds.length &&clouds[position+2]==0)
			{
				position+=2;
				jumpCounter++;
			}
			else
			{
				position+=1;
				jumpCounter++;
			}
		}
		return jumpCounter;
	}

}

//                                                      mario
//start                        							end
//0      0		1 		0 		0 		1     	0		0      
//0      1      2       3       4       5       6       7       

//jump=0,1,2,3,4,5

//we have clouds array[] where 0 denotes uncharged cloud, 1 denotes charged clouds

//constraints
//1st and last cloud must be uncharged
//2 charged clouds cannot be adjacent
//we can skip max 1 cloud in a jump

//problem statement
//calculate and display the minimum number of jumps to reach from start to end