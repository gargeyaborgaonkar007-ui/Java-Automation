package day7;

public class ReverseArrayinReverseOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {100,200,300,400,500};
		
		for(int i=a.length-1; i>0;i--) // int i-- use to reduce the value
		{
			System.out.println(a[i]);
		}
	}

}

/*
 int i=4;
while(i>=0)
{
System.out.println(a[i]);
i--;
}
}
}
*/