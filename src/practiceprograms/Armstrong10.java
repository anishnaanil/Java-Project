package practiceprograms;

public class Armstrong10 {

	public static void main(String[] args) {
		int n=153;
		int temp=n;
		int sum=0;
		int rem;
		while(n>0)
		{
			rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
		}
		if(temp==sum)
		{
			System.out.println("the number is armstrong");
		}
		else
		{
			System.out.println("the number is not armstrong");
		}
		

	}

}
