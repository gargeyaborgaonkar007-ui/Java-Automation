//Method overloading
package day12;


public class AdderMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           
		Adder addobj=new Adder();//with this Object we can access all the method
		
		addobj.sum();//1 method (no parameter is passed)
		
		addobj.sum(100,200);//2 method
		
		addobj.sum(10.5,20);//4 method call
		
		addobj.sum(20,10.6);//3 method
		
		//addobj.sum(10.5,20.5,15.0);// invalid
		
	}

}
