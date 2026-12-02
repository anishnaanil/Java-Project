package arrays;

import java.util.Scanner;

public class SingleDscanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] marks=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the marks");
		for(int i=0;i<=4;i++)
		{
			marks[i]=sc.nextInt();
			
		}
		System.out.println("The entered marks are:");
		for(int i=0;i<=4;i++)
		{
			System.out.println(marks[i]);
		}
		sc.close();
		
		

	}

}
