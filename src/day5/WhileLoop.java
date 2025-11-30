package day5;

public class WhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Example: 1 print 1... 10 number
		/*
		int i=1; // initilization
		
		while(i<=10) // condition
		{
			System.out.println(i);
			i++;//increment
		}
			*/
//Note: If the condition is true then it will run infinte time		
		// Example: 2 Print Hello message 10 time
		/*
		int i=1;
		
		while(i<=10)
		{
			System.out.println("Hello");
			i++;
		}
		*/
		
		//Example: 3 Print even number b/w 1....10
		/* Approach 1 
		int i=2;
		
		while(i<=10)
		{
			System.out.println(i);
			i+=2;// shorthand operator
		}
		
		*/
		// Approach 2
		/*
		int i=1;
		
		while (i<=10)
		{
		if(i%2==0)
		{
			System.out.println(i);
		}
			i++;
		}
		*/
		
		//Example: 4 1.......10
		
		/*
		int i=1;
		
		while (i<=10)
		{
			if (i%2==0)
			{
			System.out.println(i + "Even");
		}
		else
		{
			System.out.println(i + "Odd");
		}
			i++;
		}	
		
		*/
		
		// Example:5 10......1
		
        int i=10;
		
		while (i>0)//i<=10// this will execute infinite time if we not put the condition i--,i--
		{
			//--i;
			System.out.println(i);
			i--;
		}	
	}

}
