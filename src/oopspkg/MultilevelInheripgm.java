package oopspkg;
class Dog
{
	public void dogDetails()
	{
		System.out.println("the dog details:");
	}
}
class BabyDog extends Dog
{
	public void babyMethod()
	{
		System.out.println("the baby dog details:");
	}
}
class Pup extends BabyDog
{
	public void pubMethod()
	{
		System.out.println("pup details:");
	}
}

public class MultilevelInheripgm {

	public static void main(String[] args) {
		Pup p=new Pup();
		p.pubMethod();
		p.babyMethod();
		p.dogDetails();

	}

}
