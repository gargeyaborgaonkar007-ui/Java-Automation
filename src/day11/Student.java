package day11;

public class Student {

		// TODO Auto-generated method stub
	
		//1
		int sid; // class variable
		String sname;
		char grad;
		
	
		void printStudentData()
		{
	        // This should print the values correctly
			System.out.println(sid+"   "+sname+"   "+grad);
		}

		 
		void setStudentData(int id, String name, char gr) // three parameter // local variable
        // Set class variables using the method parameters

		{
			sid=id;     
			sname=name;
			grad=gr;
		}
		
		/*
		Student(int id, String name, char gr)// Constructor
		{
			sid=id; 
			sname=name;
			grad=gr;
			
			
}
*/
} 		
		

		