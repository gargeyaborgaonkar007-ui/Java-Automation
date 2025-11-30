package day3;

public class Logicaloperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 3) Logical operator
		//work b/w 2 boolean value 
		//return boolean value
		//boolean x=true;
		//boolean y=false;
		//System.out.println(x&&y);// false
		//System.out.println(x||y);// true(or)
		//System.out.println(!x);// false
		//System.out.println(!y);// true
		
		boolean b1=10>20;
		System.out.println(b1); // false
		
		boolean b2=10<20;
		System.out.println(b1);// true
		
		System.out.println(b1&&b2);// false
		System.out.println(b1||b2);// true
		
		System.out.println((10<20) && (20>10));// true
		
		System.out.println(!(10<20));// First we solve the bracket so its true, but because of not operator it convert to false

	}

}

//In realation operator we compare two value, but in logical opertaor we compare multiple value
//Logical operator work b/w two boolean variable or two boolean values
//By using relation operator, we can compare any type of data, but logical operator we can compare only boolean values.
