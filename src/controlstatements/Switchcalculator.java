package controlstatements;

public class Switchcalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=3,b=4;
		char c='%';
		switch(c)
		{
		case '+': System.out.println("a+b is"+(a+b));
		        break;
		case '-': System.out.println("a-b is"+(a-b));
                break;
		case '*': System.out.println("a*b is"+(a*b));
                break;
		case '/': System.out.println("a/b is"+(a/b));
                break;
		case '%': System.out.println("a%b is"+(a%b));
                break;
        default:System.out.println("invalid choice");
		}

	}

}
