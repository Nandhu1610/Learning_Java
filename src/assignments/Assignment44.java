package assignments;

//WAP to check the order if you create object 2 times
public class Assignment44 
{
	static
	{
		System.out.println("Static Initialization Block");
	}
	
	{
		System.out.println("Instance Initialization Block");
	}
	
	Assignment44()
	{
		System.out.println("Constructor");
	}
	public static void main(String[] args) 
	{
		System.out.println("Main Method");
		new Assignment44();
		new Assignment44();
	}

}
