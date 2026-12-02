package oopspkg;

public class AccessModiPrivate {
	private void add()
	{
		int a=10,b=10;
		int c=a+b;
		System.out.println(c);
	}
	public void sub()
	{
		int a=10,b = 5;
		int c=a-b;
		System.out.println(c);
	}
	protected void mul()
	{
		int a=10,b = 5;
		int c=a*b;
		System.out.println(c);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccessModiPrivate a=new AccessModiPrivate();
		a.sub();
		a.add();
		a.mul();

	}

}
