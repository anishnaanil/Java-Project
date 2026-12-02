package oopspkg;
interface Bike
{
	public void wheels();
	
}
interface BikeAcceleration
{
   public void bikeAcc();
}
class Yamaha implements Bike,BikeAcceleration
{

	@Override
	public void bikeAcc() {
		System.out.println("bike wheels");
		
	}

	@Override
	public void wheels() {
		System.out.println("bike acceleration");
		
	}
	
}

public class InterfacePgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Yamaha y=new Yamaha();
		y.bikeAcc();
		y.wheels();

	}

}
