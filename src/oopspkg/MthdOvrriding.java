package oopspkg;
class Parents
{
	public void job()
	{
		System.out.println("Doctor");
	}
	public void edu()
	{
		System.out.println("MD");
	}
}
class Son extends Parents 
{

	@Override
	public void job() {
		System.out.println("Engineer");
		super.job();
	}

	@Override
	public void edu() {
		System.out.println("Btech");
		super.edu();
	}
	
}

public class MthdOvrriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son s=new Son();
		s.job();
		s.edu();

	}

}
