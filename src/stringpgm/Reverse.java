package stringpgm;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String s=sc.next();
		char[] a=s.toCharArray();
		int j=a.length-1;
		for(int i=0;i<a.length/2;i++)
		{
			char temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			j--;
		}
		for(char temp:a)
		{
			System.out.print(temp);		}
	}

}
