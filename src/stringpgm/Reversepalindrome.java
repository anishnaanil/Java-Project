package stringpgm;

import java.util.Scanner;

public class Reversepalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string");
		String s=sc.next();
        int length=s.length();
        String rev="";
        for(int i=length-1;i>=0;i--)
        {
        	rev=rev+s.charAt(i);
        }
        if(s.equals(rev))
        {
        	System.out.println("entered string is palindrome");
        }
        else
        {
        	System.out.println("entered string is not palindrome");
        }
        sc.close();

	}

}
