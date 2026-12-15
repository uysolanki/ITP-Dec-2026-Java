package day11;

import java.util.Scanner;

public class MatrixMultiply {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no or rows in 1st matrix");
		int r1=sc.nextInt();
		
		System.out.println("Enter the no or cols in 1st matrix");
		int c1=sc.nextInt();
		
		System.out.println("Enter the no or rows in 2nd matrix");
		int r2=sc.nextInt();
		
		System.out.println("Enter the no or cols in 2nd matrix");
		int c2=sc.nextInt();
		
		if(c1==r2)
		{
			int matrix1[][]=new int[r1][c1];
			int matrix2[][]=new int[r2][c2];
			int matrix3[][]=new int[r1][c2];
			
			System.out.println("Enter Elements of 1st matrix");
			
			for(int i=0;i<r1;i++)
			{
				for(int j=0;j<c1;j++)
				{
					matrix1[i][j]=sc.nextInt();
				}
			}
			
			System.out.println("Elements of 1st matrix are \n");
			
			for(int i=0;i<r1;i++)
			{
				for(int j=0;j<c1;j++)
				{
					System.out.print(matrix1[i][j]+"\t");
				}
				System.out.println();
			}
			
			
			System.out.println("Enter Elements of 2nd matrix");
			
			for(int i=0;i<r2;i++)
			{
				for(int j=0;j<c2;j++)
				{
					matrix2[i][j]=sc.nextInt();
				}
			}
			
			System.out.println("Elements of 2nd matrix are \n");
			
			for(int i=0;i<r2;i++)
			{
				for(int j=0;j<c2;j++)
				{
					System.out.print(matrix2[i][j]+"\t");
				}
				System.out.println();
			}
			
			for(int i=0;i<r1;i++)
			{
				for(int j=0;j<c2;j++)
				{
					int sum=0;
					for(int k=0;k<c1;k++)
					{
						sum+=matrix1[i][k]*matrix2[k][j];
					}
					matrix3[i][j]=sum;
				}
			}
			
			System.out.println("Elements of 3rd matrix are \n");
			
			for(int i=0;i<r1;i++)
			{
				for(int j=0;j<c2;j++)
				{
					System.out.print(matrix3[i][j]+"\t");
				}
				System.out.println();
			}
			
			
		}
		else
		{
			System.out.println("Multiplication not possible");
		}
		
				
	}
}

//Max Number from row 1 is 63
//Max Number from row 2 is 33
//Max Number from row 3 is 46
//Max Number from row 4 is 90