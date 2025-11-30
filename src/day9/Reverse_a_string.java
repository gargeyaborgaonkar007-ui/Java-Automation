package day9;

public class Reverse_a_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
		// Approach 1
		/*
		String s = "Welcome";
	    String rev = "";
		
		for(int i=s.length()-1; i>=0;i--)
		{
			System.out.print(s.charAt(i));
		}
		
		*/
		/*
		// Approach 2
		
		String s = "Welcome";
	    String rev = "";
		
		for(int i=s.length()-1; i>=0;i--)
		{
		rev= rev+s.charAt(i);
		}
			System.out.print("Reverse string i:"+rev);
			
		*/
		
		/*
		// Approach 3: - Without using string method
		String s= "Welcome";
		
		String rev="";
		
		char a[]=s.toCharArray();// this will convert string to character type array
		for (int i=a.length-1;i>=0;i--)
		{
			System.out.println(a[i]);
		}
		*/
		
		/*
		// Approach 4:By converting string char array type
				//by converting string into array

        String s= "Welcome";	//1.Original string
        String rev = "";        // 2. An empty string 'rev' is initialized to store the reversed string.
        char a[] = s.toCharArray();  // 3. Convert the original string into a character array.
        
        System.out.print("Character Array:");
        for (int i=0; i<a.length; i++) {
        System.out.print(a[i] + " ");
        }
        
		for (int i=a.length-1;i>=0;i--)
		{
			rev= rev+a[i];
			System.out.println("Reverse string:" +rev);
			}
			
		
		/*
		// Approach  5: Using string buffer class
		
		
		StringBuffer s=new StringBuffer("Welcome");
		
		System.out.println("Reverse string:"+ s.reverse());
		
		*/
		
		// Approach 6: Using string builder class
		
		//StringBuilder s=new StringBuilder("Welcome");
		
		//System.out.println("Reverse string:" +s.reverse());
		
		
		}
}
