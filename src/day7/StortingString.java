package day7;

import java.util.Arrays;

public class StortingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s[]= {"D", "C", "B", "A"};
		
		System.out.println("Before Sorting");
		System.out.println(Arrays.toString(s));
		Arrays.sort(s);
		System.out.println("After Sorting:" + Arrays.toString(s));
	}

}
