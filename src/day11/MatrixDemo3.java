package day11;

import java.util.Scanner;

public class MatrixDemo3 {

	public static void main(String[] args) {
		
		int matrix1[][]={{45,18,63,76,12},
				        {33,12,45,19},
				        {29,36,46},
				        {25,23,90},
				        {10}};
		
		int matrix2[][]=new int[4][3];
		
		for(int i=0;i<matrix1.length;i++)
		{
			for(int j=0;j<matrix1[i].length;j++)
			{
				System.out.print(matrix1[i][j]+"\t");
			}
			System.out.println();
		}
		
		  //maxArray=45
		
		for(int i=0;i<matrix1.length;i++)
		{
			int maxRow=matrix1[i][0]; 
			for(int j=0;j<matrix1[i].length;j++)
			{
				if(matrix1[i][j]>maxRow)
				{
					maxRow=matrix1[i][j];
				}
			}
			System.out.println(String.format("Max Number from row %d is %d", (i+1),maxRow));
		}
		
	}
}

//Max Number from row 1 is 63
//Max Number from row 2 is 33
//Max Number from row 3 is 46
//Max Number from row 4 is 90