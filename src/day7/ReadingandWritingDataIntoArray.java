package day7;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;


public class ReadingandWritingDataIntoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= new int[5];
		Scanner sc= new Scanner(System.in);
		
		for (int i=0; i<a.length; i++)
		{
			System.out.println("Enter a value for the position" +i+ ":");
			a[i]=sc.nextInt();
		}
			
			System.out.println("Pritng array element..");
	        System.out.println(Arrays.toString(a));
			
		/*
		 In the provided Java program, certain symbols have specific meanings and are used for various purposes. Let's go through them:

1. `package`: It is a keyword used to declare a package name for the Java class. Packages are used for organizing classes into namespaces.

2. `{}`: These curly braces denote the beginning and end of a block of code. In Java, code blocks are used to define classes, methods, loops, and conditional statements.

3. `[]`: These square brackets denote an array type. In the program, `int[] a` declares an integer array named `a`.

4. `=`: It is the assignment operator. In the program, `int[] a = new int[5];` assigns a new integer array of size 5 to the variable `a`.

5. `new`: It is a keyword used to allocate memory and create an instance of a class or an array. In the program, `new int[5]` creates a new integer array of size 5.

6. `Scanner`: It is a class used for obtaining the input of the primitive types like int, double, etc., and strings. It provides various methods to parse and process input data. In the program, `Scanner sc = new Scanner(System.in);` creates a new Scanner object to read input from the standard input stream (`System.in`).

7. `System.out.println()`: It is a method used to print output to the standard output stream (`System.out`). In the program, it is used to print messages and array elements to the console.

8. `for`: It is a keyword used to create a loop that repeats a block of code a specified number of times. In the program, `for (int i = 0; i < a.length; i++)` is a for loop used to iterate over the elements of the array `a`.

These symbols and keywords are fundamental to Java programming and are used extensively to define and execute Java programs.
		 */
		

	}

}
