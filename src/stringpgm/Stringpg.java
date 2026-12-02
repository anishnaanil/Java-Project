package stringpgm;

public class Stringpg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="Hello";
		String s2="Aug batch";
		String s3="hello";
		//concat()
		System.out.println(s1.concat(s2));
		
		//equals()
		System.out.println(s1.equals(s3));//Hello==hello false
		System.out.println(s1.equalsIgnoreCase(s3));//Hello=hello true
		
		//toUpperCase() and toLowerCase()
		
		System.out.println(s3.toUpperCase());
		System.out.println(s1.toLowerCase());
		
		//length()
		System.out.println(s1.length());
		
		//contains()
		System.out.println(s2.contains("batch"));
		
		//trim()
		
		String s4="           hi";
		System.out.println(s4);
		System.out.println(s4.trim());
		
		//replace()
		String s5= "Hello world";
		System.out.println(s5.replace("Hello", "Hi"));
		
		//startsWith() and endsWith()
		System.out.println(s5.startsWith("Hello"));
		System.out.println(s5.endsWith("world"));
		
		//toCharArray
		char[] cArray= s5.toCharArray();
		
		//for-each
		for(char temp:cArray)
		{
			System.out.println(temp);
		}
		//split
		String s6="Welcome to Luminar";
		String[] arr=s6.split(" ");
		for(String temp:arr)
		{
			System.out.println(temp);
		}
	}

}
