package assignments;

//WAP to check the order of execution if you add one more constructor 
//to the above program and calling both constructor
public class Assignment45 
{
	static
	{
		System.out.println("Static Initialization Block");
	}
	
	{
		System.out.println("Instance Initialization Block1");
	}
	
	{
		System.out.println("Instance Initialization Block2");
	}
	Assignment45()
	{
		System.out.println("Constructor 1");
	}

	Assignment45(int a)
	{
		System.out.println("Constructor 2");
	}
	public static void main(String[] args)
	{
		System.out.println("Main Method");
		new Assignment45();
		new Assignment45(10);
	}

}
