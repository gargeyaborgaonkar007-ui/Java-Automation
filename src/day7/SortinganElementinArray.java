package day7;

import java.util.Arrays;

public class SortinganElementinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		int a[]	= {100,600,200,400,300,500};
		
		System.out.println("Before Sorting");
		
		for (int value:a)
		{
			System.out.println(value);
		}
		*/
		
		int a[]	= {100,600,200,400,300,500};
		System.out.println("Before Sorting");
		{
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		{
			System.out.println("After Sorting");	
			System.out.println(Arrays.toString(a));
		}
		}
}
}
