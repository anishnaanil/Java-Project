package oopspkg;

public class StudentCons {
	int stdid;
	String name;
	String quali;
	public StudentCons(int stdid,String name,String quali)
	{
		this.stdid=stdid;
		this.name=name;
		this.quali=quali;
	}
	public void displayDetails()
	{
		System.out.println("student id is:" +stdid);
		System.out.println("student name is:" +name);
		System.out.println("student qualification is:" +quali);
	}

	public static void main(String[] args) {
		StudentCons std1=new StudentCons(101,"Anishna","bca");
		StudentCons std2=new StudentCons(102,"Anu","bcom");
		StudentCons std3=new StudentCons(103,"Ammu","bca");
		std1.displayDetails();
		std2.displayDetails();
		std3.displayDetails();
		
		

	}

}
