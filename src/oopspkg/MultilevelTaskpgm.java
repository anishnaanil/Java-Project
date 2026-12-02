package oopspkg;
class BasicAnimal
{
	public void eat()
	{
		System.out.println("eating");
	}
	public void sleep()
	{
		System.out.println("sleeping");
	}
}
class Monkey extends BasicAnimal
{
	public void jump()
	{
		System.out.println("jumping");
	}
	public void bite()
	{
		System.out.println("bite");
	}
	
}
class Human extends Monkey
{
	public void speak()
	{
		System.out.println("speaking");
	}
}

public class MultilevelTaskpgm {

	public static void main(String[] args)
	{
		Human h=new Human();
		h.speak();
		h.bite();
		h.jump();
		h.sleep();
		h.eat();

	}

}
