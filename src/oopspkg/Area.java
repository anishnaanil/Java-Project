package oopspkg;

public class Area {
	//method without return type and without parameters
	public void circleArea()
	{
		int r=3;
		double area=3.14*(r*r);
		System.out.println(area);
	}
	//method with return type and without parameters
	public int squreArea()
	{
		int a=5;
		int c=a*a;
		System.out.println(c);
		return c;
	}
	//without return type and with parameters
	public void rectangle(int l,int b)
	{
		int rect=l*b;
		System.out.println(rect);
	}
	public int triangle(int b, int h)
	{
		double tri=0.5*b*h;
		System.out.println(tri);
		return h;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Area ar=new Area();
		ar.circleArea();
		ar.squreArea();
		ar.rectangle(2, 3);
		ar.triangle(4, 5);
		/*AccessModiPrivate a=new AccessModiPrivate();//this code from accessmodifiers
		a.sub();
		a.mul();*/
		

	}

}
