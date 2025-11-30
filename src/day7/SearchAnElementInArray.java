package day7;

import java.util.Scanner;

public class SearchAnElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a[]= {10,20,30,40,50,3700,60};
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter search number:");
		int search_element =sc.nextInt();
		
		boolean status=false;

		//search_element =300;
		
		for (int i=0; i<a.length;i++)
		{
			if (a[i]==search_element)
			{
				System.out.println("Element Found");
			status=true;
				break;
				}
		}
		if(status==false)//(!status)
			System.out.println("Element not Found");

		/*
		for (int x:a)
		{
		if (x==search_element)
		{
		System.out.println("Element Found");
	}
	}
	*/
	}
}
//This part of the code asks the user to input a number they want to search for in the array. The user input is stored in the variable search_element.

