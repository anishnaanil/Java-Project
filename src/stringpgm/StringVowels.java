package stringpgm;

import java.util.Scanner;

public class StringVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String s=sc.next();
		char[] c=s.toCharArray();
		int vow=0;
		for(char temp:c )
		{
			if(temp=='a' || temp=='e' || temp=='i' || temp=='o' || temp=='u' )
			{
				vow++;
			}
		}
		System.out.println("the vowels count is:"+vow);
		
	

	}

}
