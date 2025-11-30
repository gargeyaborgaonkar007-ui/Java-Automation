package day6;

public class Singledimensionarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Single Dimension array
		
		//1) Declare an array
		
		// Approach: 1 
		/*
	
		int a[]=new int[5];// Deceleration
		
		// Adding value into array
		a[0] = 100;
		a[1] = 200;
		a[2] = 300;
		a[3] = 400;
		a[4] = 500;
		*/
		// Approach:2 
		
		//Deceleration+adding value into array
		int a [] = {100,200,300,400,500};
		//2) Add value into array
		
		
		//3) Find length of an array
		
		System.out.println("Length of an array:" + a.length);
		
		//4) Read single value for an array
		
		System.out.println(a[4]);
		
		//5) Read multiple value of array
		
		// Normal loop
		
		for (int i=0; i<=a.length-1; i++); // i<=4, i<5, i<a.lenght
				{
			System.out.println(a[1]);		
	     }
				
		// Enhanced for loop/for ...each loop
	    
				for (int x:a)
				{
					System.out.println(x);
				}
	  
				
	}
}
