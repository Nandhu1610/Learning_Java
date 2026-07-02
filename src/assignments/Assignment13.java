package assignments;

//WAP with 2 static method,2 constructors and 2 non static method in a single program and call them in main method
public class Assignment13 
{
	static void Addition()
	{
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}	
	static void Subtraction()
	{
		int a=10;
		int b=20;
		int c=a-b;
		System.out.println(c);
	}	
	Assignment13()
	{
		System.out.println("Constructor1");
	}	
	Assignment13(int a)
	{
		System.out.println("Constructor2");
	}	
	void Multiply()
	{
		int a=20;
		int b=5;
		int c=a*b;
		System.out.println(c);
	}	
	void Divide()
	{
		int a=50;
		int b=10;
		int c=a/b;
		System.out.println(c);
	}	
	public static void main(String[] args) 
	{
		Addition();
		Subtraction();
		Assignment13 a=new Assignment13();
		a.Multiply();
		a.Divide();
		new Assignment13(10);
	}

}
