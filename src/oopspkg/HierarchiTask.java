package oopspkg;
class Member
{
	String name;
	int age;
    long phn;
    String address;
    int salary;
    
    public void printDetails()
    {
    	System.out.println("name is:"+name);
    	System.out.println("age is:"+age);
    	System.out.println("phone number:"+phn);
    	System.out.println("address:"+address);
    	System.out.println("salary:"+salary);
    }
}
class Employee extends Member
{
	String memberSpecialization;
	public void empMethod()
	{
		System.out.println("member specialization:"+memberSpecialization);
	}
}
class Manager extends Member
{
	String department;
	public void managerMethod()
	{
		System.out.println("Department:"+department);
	}
}
public class HierarchiTask {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp=new Employee();
		emp.name="Anishna";
		emp.age=22;
		emp.address="abc villa";
		emp.phn=9876;
		emp.salary=3400;
		emp.memberSpecialization="abc";
		emp.empMethod();
		emp.printDetails();
		
		Manager m=new Manager();
		m.name="Anu";
		m.age=22;
		m.address="ab villa";
		m.phn=9876;
		m.salary=3400;
		m.department="tester";
		m.printDetails();
		m.managerMethod();
		
       
	}

}
