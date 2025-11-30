package day12;
//Encapculation
public class Account {


	private int accno;//accno is a class variable 
	private String name;
	private double amount;
/*
	// Two method we created 
    void setAccno(int accno)//acno is a local variable
    {
    	this.accno=accno;// set the data from account number
    	// this keyword is always representing the class
    }
    
    int getAccno()//get the value
    {
    	return accno;
    }
    
    void setName(int name)
    {
    	this.name=name;
    }
    }
*/
	
	public int getAccno() 
	{
		return accno;
	}

	public void setAccno(int accno) 
	{
		this.accno = accno;
	}

	public String getName() 
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public double getAmount() 
	{
		return amount;
	}

	public void setAmount(double amount)
	{
		this.amount = amount;
	}
 
	//Main method
public static void main(String[] args) {

	Account acc = new Account();// acc is an object
//Here we are not directly access the variable because we make them as a private
	acc.setAccno(101);
	acc.setName("hello");
	acc.setAmount(548684);
	System.out.println(acc.getAccno());
	System.out.println(acc.getName());
	System.out.println(acc.getAmount());

	
      }
}



//Note: When ever we use class and local variable name as same use this  keyword

