package day10;

public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Employee emp1=new Employee(); // Object
	        emp1.eid=101;
	        emp1.ename="Jarvis";
	        emp1.job="Manager";
	        emp1.sal=50000;
	        emp1.display();
	        
	        Employee emp2=new Employee();
	        emp2.eid=102;
	        emp2.ename="David";
	        emp2.job="Senior Manager";
	        emp2.sal=500000;
	        emp2.display();

	}

}
