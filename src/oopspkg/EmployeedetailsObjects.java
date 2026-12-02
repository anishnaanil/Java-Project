package oopspkg;

public class EmployeedetailsObjects {
	
	
	
		int empid;
		String empName;
		String empDesgn;
		
		public void displayDetails()
		{
			System.out.println("Employee Id:"+empid);
			System.out.println("Employee name:"+empName);
			System.out.println("Employee Designation:"+empDesgn);
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeedetailsObjects emp1=new EmployeedetailsObjects();
		emp1.empid=101;
		emp1.empName="Anishna";
		emp1.empDesgn="abc";
		EmployeedetailsObjects emp2=new EmployeedetailsObjects();
		emp2.empid=102;
		emp2.empName="Anu";
		emp2.empDesgn="abcd";
		emp1.displayDetails();
		emp2.displayDetails();
		

	}


}
