package day9;

public class MutablevsImmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		//Mutable
		
		int a[] = {20,10,30,50,40};
		
		System.out.println(Arrays.toString(a));// {20,10,30,50,40};
		
		Arrays.sort(a);// mutable can change
		
		System.out.println(Arrays.toString(a));{10,20,30,50,40};
		
		*/
		
		//Immutable
		
		/*
		String s = new String("Welcome");
		
		System.out.println(s);
		
		s.concat("to java");
		
		System.out.println(s);
		
		*/
		
		// Ex: 2 
		
	    String s = new String("Welcome");
		
		System.out.println(s); // Welcome
		
		String concatstring=s.concat("to java");
		
		System.out.println(s); // Welcome---> Immutable (can't be change)
		
		System.out.println(concatstring); // Welcome
			
	}

}
