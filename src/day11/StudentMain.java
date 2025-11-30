package day11;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student stu=new Student();
		
		//1) assign data using object reference variables
		/*
		stu.sid=101;
		stu.sname="John";
		stu.grad='A';
		
		stu.printStudentData();
		
		*/
		
		//2) assigned data by calling user defined method or by using user defined method.
        // Set the data for the student
		stu.setStudentData(101, "David", 'B');
		// Print the student data
		stu.printStudentData();

        //3) Using Constructor
		//Student stu=new Student(101,"John",'A');
		//stu.printStudentData();
		
		float f= 10f;
		System.out.println(f);// type casting
		
		
	}

}
