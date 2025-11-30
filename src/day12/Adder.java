package day12;

public class Adder{
	
	int a=10, b=220;
	
	void sum()//1
	{
		System.out.println(a+b);
	}
	
	//int sum()=> int is a return type
	{
		//return(a+b);
	}
			void sum(int x, int y)//2 int x and y are two parameter
			{
				System.out.println(x+y);
			}
			//void sum(int x, int y)//2 If the method and the number of parameter is same
			//{
				//System.out.println(x+y);
			//}
			void sum(int x, double y)//3 In this the number of parameter is two, so the number of parameter is same . but  the data type is different 
			{
				System.out.println(x+y);
			}
			//void sum(int x, double y)//3 In this the method and the number of parameter is same, but  the data type is different 
			//{
			//	System.out.println(x+y);
			//}
			void sum(double x, int y)//4 In this the number of parameter is two, so the number of parameter is same, but the order of parameter is different
			{
				System.out.println(x+y);
			}
		
	}
	
/*

void sum()//1 void is return type and sum is method 
{
	System.out.println(a+b);
}

//int sum()=> int is a return type
{
	//return(a+b);
}

This two above method is duplicate still even though if we change the written type, mean in overloading we don't consider the written type we will consider only  the parameter.

*/
