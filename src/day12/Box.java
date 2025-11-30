package day12;

public class Box {

	
		// TODO Auto-generated method stub

	double width,height,depth;
	
	Box()//1. Constructor(when no parameter is passed then it is default)
	{
		width=0;
		height=0;
		depth=0;
	}

	Box(double w, double h, double d)//2
	{
		width=w;
		height=h;
		depth=d;
	}
	
	Box(double len)//3
	{
		width=height=depth=len;
	}
	
	double volume()
	{
		return(width*height*depth);
	}
	
//Note: One object we can invoke only one type of constructor
public static void main(String[] args) {
	
	//Box b = new Box();//1
	//Box b = new Box(10.35,15.5,5.0);//2
	Box b = new Box(10.5);//1

	System.out.println(b.volume());
	//        System.out.println("Volume of the box: " + myBox.volume());

}
}

/*
 Box: This is a class name. A class is a blueprint for creating objects. It defines the properties (fields) and behaviors (methods) that the objects created from the class will have.

b: This is a variable name. It is a reference variable that will hold the reference to the object created from the Box class.

new: This keyword is used to create a new instance of a class. It allocates memory for the new object and initializes it.

Box(): This is a constructor call. A constructor is a special method that is called when an object is instantiated. It initializes the newly created object. In this case, it is calling the no-argument constructor of the Box class.

So, putting it all together:

Box b declares a variable b that can hold a reference to an object of type Box.
new Box() creates a new instance of the Box class.
The = operator assigns the newly created Box object to the variable b.
After this line executes, you have a Box object created and referenced by the variable b. You can then use b to access the methods and properties defined in the Box class.

*/
