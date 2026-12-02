package controlstatements;

public class Nestedifpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age=25,weight=65;
		if(age>18)
		{
		if(weight>50)
		{
			System.out.println("eligible for blood donation");
		}
		else
		{
			System.out.println("weight is low-not eligible for blood donation");
		}

        }
		else
		{
			System.out.println("age is minor");
			}
			
}
}