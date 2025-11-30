package day7;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    //Question1: Sorting element using for loop
		// bubble short method
		/*
		int a[] = {50,20,40,10,100};
		System.out.println("Array Before sworting:" +Arrays.toString(a));

        int n = a.length;

        // Bubble Sort implementation
        for (int i = 0; i < n - 1; i++) { // Number of passes
            for (int j = 0; j < n - 1 - i; j++) { // Number of comparisons// Number of iteration (Compare two element and swapping two element)
                if (a[j] > a[j + 1]) { // Compare adjacent elements
                    // Swap a[j] and a[j + 1]
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }

        System.out.println("Array after sorting: " + Arrays.toString(a));
    }
}
*/
		/*
//Approach1
int a[] = {50,70,60,10,80,100};

System.out.println("Array element Before Sworting" +Arrays.toString(a));
Arrays.parallelSort(a);
System.out.println("Array element After Sworting" +Arrays.toString(a));

	}
}
*/
/*
//Approach2
int a[] = {,50,70,60,10,800,100};

System.out.println("Array element Before Sorting" +Arrays.toString(a));
Arrays.sort(a);
System.out.println("Array element After Sorting" +Arrays.toString(a));
}
}
*/
/*
//Approach3:Reverse descending order 

Integer x[] = {10,50,60,70,800,100};

System.out.println("Array element Before Sworting" +Arrays.toString(x));
Arrays.sort(x, Collections.reverseOrder());
System.out.println("Array element After Sworting" +Arrays.toString(x));
}
}
*/
//Question2: Finding missing no in array

		
	}
}
//question3: Find the largest/lowest number