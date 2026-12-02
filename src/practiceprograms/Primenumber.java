//Q11.prime number
package practiceprograms;
import java.util.Scanner;
public class Primenumber {

	public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the number");
       int n=sc.nextInt();
       int fact=0;
       for(int i=1;i<=n;i++)
       {
       if(n%i==0)
       {
    	 fact++;  
       }
       }
       if(fact==2)
       {
    	   System.out.println("the number is prime number");
       }
       else
       {
    	   System.out.println("the number is not prime number");
       }
       
	}
}
