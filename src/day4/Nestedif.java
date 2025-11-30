package day4;

public class Nestedif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
			if (false)
			{
				System.out.println(1);
			}
			else
			{
				System.out.println(2);
			}

		*/
		/*
			if (1==2)
			{
				System.out.println("abc");
			}
			else
			{
				System.out.println("xyz");
			}
		*/
			if (1==2)//if this Condition is true
			{
				if (2==1)//then program came to the 2 statment,for these if no else block is there 
				{
					System.out.println("abc");
				}
				else
				{
					System.out.println("123");

				}
			}
				else
				{
					if(3==3)
					{
					System.out.println("xyz");
				}
			}
	}
}
//Note the else block is execute when first block is false 
