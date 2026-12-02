package oopspkg;
class Parent
{
	int age;
	public void famName()
	{
		System.out.println("Family name");
	}
}
class Child extends Parent
{
	public void insta()
	{
		System.out.println("Insta profile");
	}
}

public class SingleInheritancePgm {

	public static void main(String[] args) {
	  Child ob=new Child();
	  ob.insta();
	  ob.famName();

	}

}
