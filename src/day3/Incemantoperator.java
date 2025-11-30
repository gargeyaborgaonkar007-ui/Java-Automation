package day3;

public class Incemantoperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 4) Increment operator (++)
		
		// case 1
		
		/*int x= 10;
		System.out.println(x);
		 x++; x=x+1 // 11 value assign to x variable // to increment by 1 by using ++ operator 
		System.out.println(x++);
		// in these case after increment we will directly print the a value
		*/
		
		// case 2 ---> post increment
			//int x =20;
			//int res=x++; //  in these case after increment, we are storing the incremented value in the variable and then we print the value
		    //  When ever we store the incremented value in a variable, what happen exactly is the current value of a is 10 so the 10 will assign to the result first after assignment incrementation will happened so the result is 10                                   
		    //System.out.println(res);// 10 
			
		// case 3 ---->	Pre increment 
			int x =20;
			int res=++x;
			System.out.println(res);

	}

}
