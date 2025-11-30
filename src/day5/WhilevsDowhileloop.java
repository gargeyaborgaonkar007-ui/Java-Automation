package day5;

public class WhilevsDowhileloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		int i=1;
		while (i<=5) // in while loop first check the condition and then statement is executed
		{
			System.out.println(i);
		}
		i++;
		*/
		
		int i=1;
		do  // In first round it does not check the condition, So statement is execute once and after that condition is verify
		{
			System.out.println(i); // Statement // So first it will print 10 here directly
			i++; // and then increment and become 11 and then check the condition that 11 is less than or equal to 5, is the condition
		}        // false so rest of the round will not executed 
		
		while(i<=5); // condition
			
	}

}
