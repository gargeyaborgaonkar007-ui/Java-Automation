package day8;

import java.util.Arrays;

public class StringMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
 //String s="Welcome";
		
		//String s = new String ("Welcome");
		
		//System.out.println(s);
		
		// length ()- return length of a string (number of character)
		
		//String s = "Welcome";
		//s.length();
		
		//System.out.println(s.length());
		//System.out.println("Welcome".length());
		
		
		
		// Concat()- Joining string
		
		/*
		String s1 = "Welcome";
		String s2 = "to java";
		String s3 = "automation";
		
		System.out.println(s1+s2);
		System.out.println(s1.concat(s2));
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println(s1.concat(s2+s3));
		System.out.println("Welcome"+"to java");
		System.out.println("Welcome".concat("to java"));
		
		*/
		
		//trim()-To remove left and right space 
		/*
		String s= "   Welcome   ";// space is also counted // no need to the type datatype
		
		System.out.println(s); // print string along with space
		System.out.println("Before trimming:"+s.length());// o/p=13
		System.out.println(s.trim());
		System.out.println("After trimming:"+s.trim().length());
		*/
		
		// charAt()- Return a character from string based on index
		// index start from 0
		
		String s= "Welcome";
		System.out.println(s.charAt(3));
		System.out.println(s.charAt(0));
		
		/*
		 charAt() is often used when you need to access individual characters in a string, such as when parsing or analyzing the content of the string.



		 */
		
		// Contains()- Return true or false //validation
		// Check string is a part of main string or not
		/*
		String s ="Welcome";
		System.out.println(s.contains("Wel"));//true
		System.out.println(s.contains("come"));//true
		System.out.println(s.contains("wel"));//false
		System.out.println(s.contains("COME"));//false
		System.out.println(s.contains("welme"));//false
		*/
		
		//equals(), equalsIgnoreCase()- Compare string
		/*
		String s1="Welcome";
		String s2="Welcome";
		
		System.out.println(s1==s2);// true
		System.out.println(s1.equals(s2));//true
		System.out.println(s1.equals("welcome"));//false
		System.out.println(s1.equalsIgnoreCase("Welcome"));//true
		
		*/
				
		// replace()- replace single/multiple sequence of character in a string 
		/*
		String s="Welcome to selenium java selenium python on selenium";
		System.out.println(s.replace('e','X'));
		System.out.println(s.replace("selenium","playwright"));
		
		*/
		
		// Substring()- Exact substring from the main string 
		//String s="Welcome";
		//System.out.println(s.substring(0,3));		
		
		/*
		// Split ()- Split the string into multiple parts based  on delimeter
		
		String s= "abc@gmail.com";
				String a[]=s.split("@");
				System.out.println(Arrays.toString(a));
			System.out.println(a[0]); //abc
			System.out.println(a[1]); // @gmail.com
			
		// ex: 1
			
			String amount = "$15,20,55";
			
		    System.out.println(amount.replace("$","")); // 15,20,55
		    System.out.println(amount.replace("$","").replace(",", ""));//152055
		    
		// ex: 2
		    
		    s= "abc,123@xyz";
		    
		    String arr1[]= s.split(","); // abc   123@xyz
		    System.out.println(Arrays.toString(arr1)); // [abc, 123@xyz]
		    
		    String arr2[]= arr1[1].split("@");
		    System.out.println(Arrays.toString(arr2)); // [123, xyz]
		    System.out.println(arr1[0]); //abc
		    System.out.println(arr2[0]); //123
		    System.out.println(arr2[1]); //xyz
		
		// ex 3
		    
		    s = "abc 123";
		    String ar[] = s.split(" ");
		    System.out.println(Arrays.toString(ar)); //[abc, 123]
		    
	   // ex: 4 
		    
		    String name="John Kenedy";
		    
		    System.out.println(name.contains("john"));
		    System.out.println(name.replace('J', 'j').contains("john"));
		    System.out.println(name.toLowerCase().contains("john"));
		    
		 */  
		/*
		s="abc,123@xyz";
		
		String firststring=(s.split(",") [0]);//abc
		String secondstring=(s.split(",") [1].split("@")[0]);//123
		String thridstring=(s.split(",") [1].split("@")[1]);//xyz

		System.out.println(firststring);
		System.out.println(secondstring);
		System.out.println(thridstring);
        */
		
	}

}
