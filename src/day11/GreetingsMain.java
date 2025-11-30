package day11;

public class GreetingsMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		Greetings gr = new Greetings();
		
		gr.m1(); //1  
		
		//2 No parameter but return some value
		String s=gr.m2();// return string type of o/p //2
		System.out.println(s);
		System.out.println(gr.m2());

		
		gr.m3("John"); // 3
		
		String var=gr.m4("David"); //4
		System.out.println(var);
		
	}

}
