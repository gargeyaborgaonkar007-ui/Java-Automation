package day6;

public class Assignment {

	public static void main(String[] args) {
		/*
		//Question1: Find the sum of even digit  Elements in array
		//a{1,2,3,4,5} sum 15
		int a[] ={1,2,3,4};
		int sum=0;
	
		for (int value:a) 
		{
			if(value%2==0) 
			{
				int temp = value;
				while(temp>0) {
			sum+=temp%10;
			temp/=10;
			//sum++;
		    }
	    }
		}	
		System.out.println("Sum of digit:" +sum);


		/*
		//Question2: Print even an odd no from array
		
		int a[]= {100,200,52,32,45,78,29,74};
		int even=0;
		int odd=0;
		
		for (int value : a) 
		{
			if (value%2==0) 
			{
				even++;
			}
			else
			{
			odd++;
		}
		}	
		System.out.println("Number of even number:" +even);
		System.out.println("Number of odd number:" +odd);
		*/
		
//Question3: Find sum of element in array
		
			
	int a	[] = {1, 2, 3, 4}; // Array
        int sum = 0; // Variable to store the sum

        // Loop through the array to sum all elements
        for (int value : a) {
            sum += value; // Add the value to sum
        }

        // Output the sum of elements in the array
        System.out.println("Sum of elements: " + sum);
    

	}


	}


