package oopspkg;
abstract class Car
{
	abstract public void speed();
	abstract public void mileage();
}
class Kia extends Car
{

	@Override
	public void speed() {
		System.out.println("kia speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("kia mileage");
		
	}
	
}
class Honda extends Car
{

	@Override
	public void speed() {
		System.out.println("honda speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("honda mileage");
		
	}
	
}

public class AbstrctPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Kia k=new Kia();
		k.speed();
		k.mileage();
		Honda h=new Honda();
		h.speed();
		h.mileage();

	}

}
