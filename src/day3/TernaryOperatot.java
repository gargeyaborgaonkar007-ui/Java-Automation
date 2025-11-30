package day3;

public class TernaryOperatot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// var = exp ? result1 : result2
		
		//Example1
		
		//int a=200, b=100;
		//int res = (a<b)?a:b;
		//Condition1: If a<b expression is false, so the value of b will  assign to res.
		//Condition2; If a<b expression is true, so the value of a will assign to res
		
		//System.out.println(res);
		
		//Example2
		
		short person_age= 20;
		String res1 = (person_age>=18)? "Eligible" : "Not Eligible";
		System.out.println(res1);
			
		//Example3
		
		int x=(1==2)?100:200;
		System.out.println(x);

	}

}
