package day11;

import java.util.Scanner;

public class MatrixDemo2 {

	public static void main(String[] args) {
		
		int matrix1[][]={{45,18,63},
				        {33,12,19},
				        {29,36,46},
				        {25,23,90}};
		
		int matrix2[][]=new int[4][3];
		
		for(int i=0;i<4;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(matrix1[i][j]+"\t");
			}
			System.out.println();
		}
		
		int maxArray=matrix1[0][0];   //maxArray=45
		
		for(int i=0;i<4;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(matrix1[i][j]>maxArray)
				{
					maxArray=matrix1[i][j];
				}
			}
		}
		
		System.out.println("Max Number from entire matrix is "+maxArray);
	}

}
