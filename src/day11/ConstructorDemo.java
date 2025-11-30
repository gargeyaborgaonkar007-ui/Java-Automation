package day11;

public class ConstructorDemo {
	
	int x,y;
	
	ConstructorDemo() // Default 
	{
		x=110;
		y=220;
	}
	
	ConstructorDemo(int a,int b) // Paramerterized
	{
		x=a;
		y=b;
	}
	
	void sum()
	{
		 System.out.println(x+y);
	}

	public static void main(String[] args) {
		
		//ConstructorDemo cd =new ConstructorDemo(); // invoke default
		ConstructorDemo cd =new ConstructorDemo(10,20);

		cd.sum();


	}

}
