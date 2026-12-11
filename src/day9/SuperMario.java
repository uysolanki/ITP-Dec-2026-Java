package day9;

public class SuperMario {

	public static void main(String[] args) {
		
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