package day9;

public class StringComparison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Case: 1 
		
		/*
		String s1="Welcome";
		String s2="Welcome";
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		
		*/
		
		// Case: 2 
		/*
		String s1= new String("Welcome");
		String s2= new String("Welcome");
		System.out.println(s1);
		System.out.println(s2);
		
		System.out.println(s1==s2); // false (Compare the object)
		System.out.println(s1.equals(s2)); // true (Compare the value of object)
		*/
		
		// Case: 3
		/*
		String s1="abc";
		String s2=new String("abc");
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		*/
		
		// Case: 4
		
		String s1="Welcome";
		String s2= new String("Welcome");
		String s3=s2;
		
		System.out.println(s1==s2);// false
		System.out.println(s1.equals(s2));// true
		
		System.out.println(s2==s3);// true
		System.out.println(s2.equals(s3));// true
		
		System.out.println(s1==s3);// false
		System.out.println(s1.equals(s3));// true
		
	}

}
