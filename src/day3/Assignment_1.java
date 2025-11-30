package day3;

public class Assignment_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Q1. Swapping of two number

		int a=10, b=20, c=30;
		System.out.println("Before swapping value are.."+a+"  "+b);
		//Logic1 - third variable
		int t=a;
		a=b;
		b=t;
		System.out.println("After swapping value are.."+a+"  "+b);

		//Logic2 - use + & - without using third variable
		a=a+b;// 10+20=30
		b=a-b;//30-20=10
		a=a-b;//30-10=20
		
		//Logic3 - use * & / without using third variable
		//here a & b values should not be zero
		a=a*b;// 10*20=200
		b=a/b;//200/20=10
		a=a/b;//200/10=20
		
        //Logic4 - bitwise XOR (^)
		a=a^b;//10ˆ20=30
		b=a^b;//30^20=10
		a=a^b;//30^10=20
		
		//Logic5- Single statement
		//a=10 b=20
		
		b=a+b-(a=b);
		
		
		System.out.println("a=" +a+ "");
		//System.out.println("a=" +(a));
		System.out.println("b=" +b+ "");
		System.out.println("c=" +c+ "");
		
		/*
		int temp = a;
		
		temp = b;
		a=b;
		a= temp;
		
		temp = c;
		b=c;
		b = temp;
		c = temp;
		*/
		
		int temp = a;
        a = b;
        b = c;
        c = temp;
		System.out.println("After swape:");
		System.out.println("a=" + a+"");
		System.out.println("b=" + b+"");
		System.out.println("c=" + c+"");
		
				
		
		
	}

}
