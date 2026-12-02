package controlstatements;

public class Greaternumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=180,b=25,c=160;
		/*if(a>b)
		{
			System.out.println("a is greater");
		}
		else if(b>c)
		{
			System.out.println("b is greater");
		}
		else if(a>c)
		{
			System.out.println("a is greater");
		}
		
		else
		{
			System.out.println("c is greater");
		}*/
		
		if(a>b && a>c)
		{
			System.out.println("a is greater");
		}
		else if(b>a && b>c)
		{
			System.out.println("b is greater");
		}
		else
		{
			System.out.println("c is greater");
		}
		
			

	}

}
