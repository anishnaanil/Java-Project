package oopspkg;

public class ExceptionHandlingPgm {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
		int a=10,b=5;
		int c=a/b;
		System.out.println(c);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("hello");
		
		try
		{
			String s=null;
			int sLength=s.length();
			System.out.println(sLength);
		}
		catch(Exception e1)
		{
			System.out.println(e1.getMessage());
		}
		try
		{
		int arr[]=new int[2];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		}
		catch(Exception e2)
		{
			System.out.println(e2.getMessage());
		}
		System.out.println("hiii");
		
		
	}

}
