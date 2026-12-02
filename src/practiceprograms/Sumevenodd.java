//Q6.sum of even and odd
package practiceprograms;
import java.util.Scanner;
public class Sumevenodd {
	public static void main(String[] args) {
		int evensum=0;
		int oddsum=0;
		int[] n=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the marks");
		for(int i=0;i<=4;i++){
			n[i]=sc.nextInt();	
		}
		for(int i=0;i<=4;i++){
			if(n[i]%2==0){
				evensum=evensum+n[i];
			}
			else{
				oddsum=oddsum+n[i];
			}
		}
		System.out.println("sum of even numbers are:"+evensum);
		System.out.println("sum of odd numbers are"+oddsum);
	}
}
