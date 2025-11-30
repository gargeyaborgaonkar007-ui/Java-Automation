package day5;

public class Assignment3 {

	private static int i;

	public static void main(String[] args) {
/*
		// Question: 1 Reverse a number 
		
		int i=1234, reverse=0;
		for (; i != 0;) {
            int temp = i % 10;
            reverse = reverse * 10 + temp;
            i /= 10;
        }
        
        // Print the reversed number
        System.out.println("Reversed number: " + reverse);
       
		
		//Question: Reverse number other logic
		
		int i=12355, reverse=0;
		
		if (i>=0) {
		} else
			i = 0;
				
				for (;i!=0;)
				{
					 int temp=i%10;
				reverse= reverse * 10 +temp;
				i/=10;
				}
		System.out.println("Reverse number:" +reverse);
		
	}
}
	Reverse number 3 logic
		
int a = 121;             // Declare and initialize the number to be reversed
int reverse = 0;         // Variable to store the reversed number
int i = a > 0 ? a : 0;   // Conditional assignment: If a > 0, set i = a, otherwise set i = 0

// The loop to reverse the number
for (; i != 0;) {
int temp = i % 10;   // Get the last digit of i (the remainder when divided by 10)
reverse = reverse * 10 + temp;  // Add the digit to the reversed number
i /= 10;             // Remove the last digit from i by integer division by 10
}

System.out.println("Reverse number: " + reverse);  // Output the reversed number


		
// Question2: Palindrome number
		
int i=12355; 
int reverse=0;
int original=i;
		if (i>=0) {	
				for (;i!=0;)
				{
					 int temp=i%10;
				reverse= reverse * 10 +temp;
				i/=10;
				}
	}
				else {
				i=0;
				}
				//Check if the number is palindrome
				if(original==reverse) {
				System.out.println("The number is palindrome number");
				}
				else {
					System.out.println("The number is not a palindrome number");
				}
	}
}
		
		//System.out.println("Reverse number:" +reverse);

	
//Question3: Count a number of digit in a number
//In put : 43425
 
int num = 434256;
int count=0;

while(num>0) {
	
	num=num/10;
    count++;
}
     System.out.println("Number of digit:" +count);

}

	}
	


 
//o/p:6
//Question4: count no of even and odd digit in a number
//i/p:2456
//o/p:2 even 2 odd

int num=24567;
int even_count=0;
int odd_count=0;

while(num>0) {
	int rem=num%10;
	if (rem%2==0)
	{
		even_count++;
	}
	else {
	odd_count++;
	}
	num=num/10;
}
System.out.println("Number of even number:" +even_count);
System.out.println("Number of odd number:" +odd_count);

	}
}

*/


//Question5: Find sum of digit in a number
//i/p: 1234
//sum=10
		
		int num=1234;
		int sum=0;
		
		while(num>0) {
			
			sum= sum+num%10;
			num=num/10;
		}
			System.out.println("Sum of digit:" +sum);

		}
		
}

		
		
		
