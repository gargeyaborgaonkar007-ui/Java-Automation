package day4;

public class Assignment {
	
	public static void main (String[] args) {
		
		// Question 1: Largest of 2 number (if else / ternary)
		/*
		int a=100, b=200;
		
		if (a>=b)
		{
			System.out.println("a is largest number");
		}
		else 
		{
		System.out.println("b is the largest number");
		}
		*/
		
		// By ternary operator
		/*
		int a=100, b=200;
		
		int x = (a>b)? a:b;
		{
			System.out.println(x);
		}
		*/
		
		// Question 2: Smallest of 3 number
		/*
		int a=40, b=30,c=20;
		
		if (a<b)
		{
			System.out.println("a is the smallest number");
		}
		else if (b<c)
		{
			System.out.println("b is the smallest number");
		}
		else if (a<c)
		{
			System.out.println("c is the smallest number");
		}
		
		
        int a=40, b=30,c=20;
		
		if (a>b && a<c)
		{
			System.out.println("a is the smallest number");
		}
		else if (b>a && b>c)
		{
			System.out.println("b is the smallest number");
		}
		else if (a>c && c<a)
		{
			System.out.println("c is the smallest number");
		}
		*/
		
		// Question 3: Print week no based on the week name 
		
		// Text Representation: The colon : is commonly used as a separator or delimiter in text representations of data. In this case, weekno:1 might be representing the first week number. The colon is used to separate the "weekno" identifier from the actual week number, which is 1.


		
		String weekname = "Sunday";
		{
		switch (weekname)
		{
		case "Sunday": System.out.println("weekno:1");
		break;
		case "Monday": System.out.println("weekno:2");
		break;
		case "Tuesday": System.out.println("weekno:3");
		break;
		case "Wednesday": System.out.println("weekno:4");
		break;
		case "Thursday": System.out.println("weekno:5");
		break;
		case "Friday": System.out.println("weekno:6");
		break;
		case "Saturday": System.out.println("weekno:7");
		}
	}

}
}
