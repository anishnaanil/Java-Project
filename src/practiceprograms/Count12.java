//Q12.count the number of positive,negative and zeros
package practiceprograms;
import java.util.Scanner;
public class Count12 {

	public static void main(String[] args) {
		int positive=0;
		int negative=0;
		int zero=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the numbers");
		int[] n=new int[6];
		for(int i=1;i<=5;i++)
		{
			
			n[i]=sc.nextInt();
		}
		for(int i=1;i<=5;i++)
		{	
			if(n[i]>0)
			{
				positive++;
			}
			else if(n[i]<0)
			{
				negative++;
			}
			else
			{
				zero++;
			}
		}	
		System.out.println("the number of positive numbers are:"+positive);
		System.out.println("the number of negative numbers are:"+negative);
		System.out.println("the number of zeros are:"+zero);
	}

}
