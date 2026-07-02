package assignments;

//WAP to show the order of execusion when SIB,IIB,Main method and constructor are present
public class Assignment43 
{
	static
	{
		System.out.println("Static Initialization Block");
	}
	
	{
		System.out.println("Instance Initialization Block");
	}
	
	Assignment43()
	{
		System.out.println("Constructor");
	}
	public static void main(String[] args) 
	{
		System.out.println("Main Method");
		new Assignment43();
	}

}
