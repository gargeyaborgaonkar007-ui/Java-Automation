package day10;

public class StudentMain {

	public static void main(String[] args) 
	{
		Student stu1=new Student();
		stu1.sd =101;
		stu1.sname="smith";
		stu1.grad='A';
		stu1.printData();
		
        Student stu2=new Student();		
		stu2.sd =102;
		stu2.sname="John";
		stu2.grad='A';
		stu2.printData();// call the object
		
		//Creating object without reference variable
		
		//new Student();

		//new Student().sd=102;
		//new Student().printData();
	}

}
