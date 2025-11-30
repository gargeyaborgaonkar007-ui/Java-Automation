package day7;

import java.util.Scanner;

public class FindNoOfRepetation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub..
		
		int a[]= {100,200,100,300,100,400,100};
		//int num =100;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number:");
		
		int num = sc.nextInt();
		
		int count=0;
		int i;
		for(i=0; i<a.length; i++) {
			if (a[i]==num) {
				count++;
			}
			}
		
/*
		for (int value:a)
		{
			if (value==num) 
			{
				count++;
				
			}

		}
		*/
        System.out.println("Number " + num + " is repeated: " + count + " times.");

	}

}


//}
