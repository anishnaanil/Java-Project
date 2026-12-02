package oopspkg;


public class MthdOvrldPgm {
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println(d);
	}
	public void add(double a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MthdOvrldPgm m=new MthdOvrldPgm();
		m.add();
		m.add(2, 3);
		m.add(2, 3, 4);
		m.add(2.5, 2.5);

	}

}
