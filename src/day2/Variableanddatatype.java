package day2;

public class Variableanddatatype {		

	public static void main(String[] args) {				
		
		//int a; //declaration
		//a=100; //assignment
		
		//int a=100; //declaration+assignment
				//System.out.println(a);
				//int a=100;
				//int b= a;
				//System.out.println(b++);

			/*
			//Approach1 --> If all approach variable belong to same different data type
			//    int a =100;
		    //    int b=100;
			//    int c=200;
				
			// Approach2 --> If all approach variable belong to same data type
				int a,b,c,
				a=100;
				b=200;
				c=300;
				*/
			// Approach3 --> If all approach variable belong to same data type
				int a=100,b=200,c=300;
				System.out.println("value of a:" +a);
				System.out.println("value of a:" +b);
				System.out.println("value of a:" +c);
			 System.out.println(a+" "+b+" "+c);// We have to give space b/w each a every variable (Space is just like a string)
			 }

}

/*
Note: The + operator is used for concatenating (joining together) strings and variables in Java. Let's break it down:

a[0], a[1], a[2], a[3], and a[4] are array elements, which are of type int.
" " is a string literal containing a single space. It's used to separate the elements when printing them.
Each array element a[i] is converted to a string by Java automatically when it's concatenated with another string using the + operator.
So, when you use + between array elements and " ", it joins the elements and spaces together to form a single string that is then printed by System.out.println.
("value of a:" +a)
In these ("value of a:") is a string and a is integer variable. We cannot directly combine both integer value and string value.

*/
