package oopspkg;

import java.util.Scanner;

interface Banking
{
	public void accountDetails(String name,int acno,String br);
	public void withdraw(int wamt);
	public void deposit(int amt);
	public void balance();
}
class Sbi implements Banking
{
    int bal=50000;
	@Override
	public void accountDetails(String name, int acno, String br) {
		// TODO Auto-generated method stub
		System.out.println("Account Holder:"+name);
		System.out.println("Account Number:"+acno);
		System.out.println("Branch:"+br);	
	}

	@Override
	public void withdraw(int wamt) {
		System.out.println("Withraw amount:"+wamt);
		bal=bal-wamt;
		System.out.println("After withrowal amount:"+bal);
	}
	@Override
	public void deposit(int amt) {
		bal=bal+amt;
		System.out.println("Despodited amount:"+amt);
		System.out.println("After deposit balnce:"+bal);	
	}
	@Override
	public void balance() {
		// TODO Auto-generated method stub
		System.out.println("Balance"+bal);	
	}
}
public class BankTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name of the account holder");
		String name=sc.nextLine();
		System.out.println("Enter the account number");
		int acno=sc.nextInt();
		System.out.println("Enter the branch of the account holder");
		String br=sc.next();
		System.out.println("Enter the deposit amount");
		int amt=sc.nextInt();
		System.out.println("Enter the withdrawal amount");
		int wamt=sc.nextInt();
		Sbi s=new Sbi();
		s.accountDetails(name, acno, br);
		s.balance();
		s.deposit(amt);
		s.withdraw(wamt);
			
	}

}
