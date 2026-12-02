//Q8.Average of 10 integers using loop
package practiceprograms;

import java.util.Scanner;

public class Avg8 {

	public static void main(String[] args) {
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter 10 integers");
		for(int i=1;i<=10;i++)
		{
			int n=sc.nextInt();
			sum=sum+n;
		}
		float average=sum/10;
		System.out.println("average of 10 integers are:"+average);
	}

}
