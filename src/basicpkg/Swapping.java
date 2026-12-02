package basicpkg;

public class Swapping {

	public static void main(String[] args) {
		int a=40,b=30;
		// using a new variable c
		/* int c=a;
		System.out.println("value of a is:"+(a=b));
		System.out.println("value of b is:"+(b=c));*/
		
		//without using additional variables
		
		/*System.out.println("value of a+=b:"+(a+=b));//70
		System.out.println("the value of b=a-b :"+(b=a-b));// b=40,70-30 so b=a-b
		System.out.println("the value of a%=b:"+(a%=b));//70%40=30
		System.out.println(a);
		System.out.println(b);*/
		
		System.out.println("the value of a=a+b :"+(a=a+b));
		System.out.println("the value of b=a-b :"+(b=a-b));
		System.out.println("the value of a=a-b :"+(a=a-b));
		System.out.println(a);
		System.out.println(b);
	}
	
}