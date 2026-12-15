package day11;

import java.util.Scanner;

public class MatrixDemo {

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
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number for matrix");
		
		for(int i=0;i<4;i++)
		{
			for(int j=0;j<3;j++)
			{
				matrix2[i][j]=sc.nextInt();
			}
		}
		
		
		
		
	}

}
