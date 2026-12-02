package oopspkg;
class BasicTv
{
	public void tvRemote() 
	{
		System.out.println("tv remote");
	}
}
class SmartTv extends BasicTv
{
	public void SmarttvMethod()
	{
		System.out.println("smart tv method");
	}
}
class Tv extends SmartTv
{
	public void Tvmethod()
	{
		System.out.println("tv features");
	}
}
public class MultilevelTv {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tv t=new Tv();
		t.Tvmethod();
		t.SmarttvMethod();
		t.tvRemote();

	}

}
