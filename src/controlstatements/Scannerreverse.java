//Q5.reverse of a given number

package controlstatements;

import java.util.Scanner;

public class Scannerreverse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int num;
		int reverse=0;
		while(n>0)
		{
			num=n%10;
			reverse=reverse*10+num;
			n=n/10;
		}		
		System.out.println("reversed number is:"+reverse);
	}

}
