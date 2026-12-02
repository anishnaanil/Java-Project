package oopspkg;

import java.util.Scanner;

interface Bank
{
	public void accountDetails();
	public void withdraw();
	public void deposit();
	public void balance();
}
class SBII implements Bank
{
	Scanner sc=new Scanner(System.in);
	int balance=100000;
	int accnum;
	int withdraw;
	int deposit;
	String bankName="SBi";
	@Override
	public void accountDetails() {
		System.out.println("enter your account number:");
		accnum=sc.nextInt();
		System.out.println("your account details:"+accnum+balance+bankName);	
	}
	@Override
	public void withdraw() {
		System.out.println("enter the Withraw amount:");
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("After withrowal amount:"+balance);
		
	}
	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println("enter the deposited amount");
		deposit=sc.nextInt();
		balance=balance+deposit;
	
		System.out.println("After deposit balnce:"+balance);
		
	}
	@Override
	public void balance() {
		// TODO Auto-generated method stub
		System.out.println("balance is:"+balance);
		
	}
	
}

public class BankTask2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SBII s=new SBII();
		//s.accountDetails();
		s.deposit();
		

	}

}
