package day9;

public class StringvsStingBuffervsStringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// String = Immutable
		/*
		String s ="Welcome";
		
		s.concat("to join");
		
		System.out.println(s);
		
		*/
		
		// String Buffer= Mutable
		
		StringBuffer s= new StringBuffer ("Welcome");
		
		//s.concat("to java");//The method concat(String) is undefined for the type StringBuffer
		s.append("to java");

		System.out.println(s);

		// StringBuilder
          StringBuilder s1= new StringBuilder ("Welcome");
		
		//s.concat("to java");//The method concat(String) is undefined for the type StringBuffer
		s1.append("to java");

		System.out.println(s);
	}

}
