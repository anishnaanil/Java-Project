package arrays;

import java.util.Scanner;

public class Multiarrayscanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] marks=new int[3][2];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the marks");
		for(int i=0;i<=2;i++)
		{
			for(int j=0;j<=1;j++)
			{
				marks[i][j]=sc.nextInt();
			}
			
			
		}
		for(int i=0;i<=2;i++)
		{
			for(int j=0;j<=1;j++)
			{
				System.out.println(marks[i][j]);
			}
		}

	}

}
