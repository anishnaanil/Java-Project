package practiceprograms;

public class Reverse5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int reverse=0;
		int n=12345;
		int rem;
		while(n>0)
		{
		 rem=n%10;
		 reverse=reverse*10+rem;
		 n=n/10;
		}
		System.out.println("the reversed value is:"+reverse);

	}

}
