package day10;

public class Employee {
	
	// Variables
	int eid;
	String ename;
	String job;
	int sal;
	
	// Methods
	void display()
	//void= This mehod will not return any result for us
	//display= Is a name of method 
	{
	System.out.println(eid);
	System.out.println(ename);
	System.out.println(job);
	System.out.println(sal);
	}
	public static void main(String[] args) 
	{
        Employee emp1=new Employee(); // Object
        //How to assign the data into variables.?
        //1.So to to access these variables we have to use object reference variable.
           // So to access the variables what we can do.
           // emp one dot.
            //Now we can see as soon as you say MP one dot it will show you all the variables.
        emp1.eid=101;
        emp1.ename="Jarvis";
        emp1.job="Manager";
        emp1.sal=50000;
        emp1.display();// So our display method will do display method will print the data for all the variables.
        
        Employee emp2=new Employee();
        emp2.eid=102;
        emp2.ename="David";
        emp2.job="Senior Manager";
        emp2.sal=500000;
        emp2.display();
	
//Object will be created only within the main method 
//We should not create an object anywhere else or any other method Why?
        /*
         So objects should be created only in the main method.

Why?

Because whenever you run the class or whenever you execute your class, execution will start from the

main method.

Okay, your JVM Java will always look for the main method.

As soon as it found this main method then execution will start.

So whenever the execution starts, objects will be created.

So whenever the main method is invoking at the time of invoking the main method, objects also will

be created at the runtime.

So objects will be created only within the main method.

We should not create anywhere else, only within the main method objects will be created.
         */
	}

}
