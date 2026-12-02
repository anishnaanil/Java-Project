package oopspkg;
class Animal
{
	public void eatMethod()
	{
		System.out.println("eat method");
	}
	public void sleepMethod()
	{
		System.out.println("sleep method");
	}
}
class Lion extends Animal
{
	public void lionMethod()
	{
		System.out.println("lion method");
	}
}
class Tiger extends Animal
{
	public void TigerMethod()
	{
		System.out.println("tiger method");
	}
}

public class HierarchicalInheriPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Lion li=new Lion();
		li.eatMethod();
        li.lionMethod();
        li.sleepMethod();
        
        Tiger ti=new Tiger();
        ti.eatMethod();
        ti.sleepMethod();
        ti.TigerMethod();
	}

}
