package day12;

public class OverloadingMainMethod {

	void main(int x)//this is also a main method and int x as a parameter
	{
		System.out.println(x);
	}
	
	void main(String s)
	{
		System.out.println(s);
	}
	
	void main(String s1, String s2)
	{
		System.out.println(s1+s2);// Concatention
	}

public static void main (String[] args) {
//In this main method method we create a object
	
	OverloadingMainMethod ov = new OverloadingMainMethod();
	ov.main(100);
	ov.main("John");
	ov.main("hello","John");
	
	
}
}

//Note: We can overload main method 
//only the parameter is consider in overloading
//args is a sting array type of argument and args is a parameter it is not a fixed
//In this main method why this parameter is a string type of an array, because this main method can take string array as an argument but from 
//where we can pass these parameter through command line arugment in java