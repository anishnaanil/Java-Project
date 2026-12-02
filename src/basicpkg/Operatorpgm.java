package basicpkg;

public class Operatorpgm {

	public static void main(String[] args) {
		// Operators
		// Arithmetic operators
		
		System.out.println(5+9+"L"+25+30);//output:5+9=14 then print L,so 14L2530
		
		int a=40,b=20;
		System.out.println("The value of a+b= "+(a+b));
		System.out.println("The value of a-b= "+(a-b));
		System.out.println("The value of a*b= "+(a*b));
		System.out.println("The value of a/b= "+(a/b));
		System.out.println("The value of a%b= "+(a%b));
		
		//Relational operators
		
		System.out.println("The value of a==b: "+(a==b));
		System.out.println("The value of a>b:"+(a>b));
		System.out.println("The value of a<b:" +(a<b));
		System.out.println("The value of a>=b:"+(a>=b));
		System.out.println("The value of a<=b:" +(a<=b));
		System.out.println("The value of a!=b:"+(a!=b));
		
		//Assignment operators
		
		System.out.println("value of a+=b:"+(a+=b));//a=60
		System.out.println("The value of a-=b:"+(a-=b));//a=20
		System.out.println("the value of a/=b:"+(a/=b));//a=2
		System.out.println("the value of a*=b:"+(a*=b));//a=40(20*2)
		
		//Logical operators 
		String userName="Anishna";
		String userPwd="Anishna123";
		System.out.println(userName=="Anu" && userPwd=="Anishna123");
		System.out.println(userName=="Anu" || userPwd=="Anishna123");
		System.out.println(!(userName=="Anu"));
	    
		//unary operators ++,--
		int x=5;
		System.out.println(x++);// post increment, first print so print 5 then increment
		System.out.println(x);
		System.out.println(x--);// post decrement,first print then decrement 
		System.out.println(x);
		
		System.out.println(++x); // pre increment,directly increment
		System.out.println(--x);// pre decrement,directly decrement
		
		// Ternary operator-- Conditional operators
		int c1=10,c2=20;
		String s=c1>c2?"c1 is greater":"c2 is greater";
		System.out.println(s);
		
		
		
		

	}

}
