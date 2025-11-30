package day6;

public class Twodimensionarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// 1) Declare an array
  
		// approach: 1
		/*
		int a [][] = new int [3][2];// deceleration// it is fixed 
		int  [][] a = new int [3][2];
		int []a[] = new int [3][2];
		
		//Adding value to array
		a[0][0] = 100;
		a[0][1] = 200;
		
		a[1][0] = 300;
		a[1][1] = 400;
		
		a[2][0] = 500;
		a[2][1] = 600;
		
		*/
		
		// Approach:2 
		//int a [][] = { {100,200}, {300,400}, {500,600}};
		
		// 2) Find size of an array
		//int a [][] = { {100,200}, {300,400}, {500,600}};
		//System.out.println("Lenght of row:" +a.length);
		//System.out.println("Lenght of columns:" +a[0].length);
		
		// Read single value from array
		//int a [][] = {{100,200}, {300,400}, {500,600}};
		//System.out.println(a[2][1]);
		
		// Read data form 2d array all the and column
		
		//int a [][] = { {100,200}, {300,400}, {500,600}};
		
		// Normal for 
		//int a [][] = { {100,200}, {300,400}, {500,600}};
		
		//for (int i=0; i<=2; i++) // row number is 0 , i<=a.length-1 
		//{
			//for (int j=0; j<=1; j++) // columns is 0 // j<=a[i].length-1
			//{
			//	System.out.println(a[i][j]+"  ");// to print array in tabular formate
			//}
			//System.out.println();
			
		// Enhanced for loop
		int a [][] = { {100,200}, {300,400}, {500,600}};
			for (int arr []:a)//A contian rows and column the value of a is 100 and 200 that will assign to arr variable, why it is (arr) array variable  is single  because it hold multiple values
			{
				for (int x:arr)
				{
					System.out.println(x+"   ");
					{
						System.out.println();
					}
				}
			}
		}
	}


