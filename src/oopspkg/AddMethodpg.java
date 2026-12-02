package oopspkg;

public class AddMethodpg {
	//method without return type and without parameters
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	//method with return type and without parameters
	public int sub()
	{
		int t=12,q=15;
		int d=t-q;
		System.out.println(d);
		return d;
	}
	//without return type and with parameters
	public void mul(int a,int b)
	{
		int c=a*b;
		System.out.println(c);
	}
	//with return type and with parameters
	public int div(int a, int b)
	{
		int c=a/b;
		System.out.println(c);
		return c;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AddMethodpg p=new AddMethodpg();
		p.add();
		p.sub();
		//int marks=p.sub();
		//System.out.println(marks);
		p.mul(3, 4);
		p.div(4, 2);
		

	}

}
