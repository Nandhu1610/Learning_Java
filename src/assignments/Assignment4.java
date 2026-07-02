package assignments;

//Write a program on +,-,*,/ and % operators

public class Assignment4
{
	static void add()
	{
		int a=10;
		float b=20.5f;
		float c=a+b;
		System.out.println(c);
	}
	
	static void sub()
	{
		float a=15.56f;
		double b=25.5645565;
		double c=b-a;
		System.out.println(c);
	}
	
	static void mul()
	{
		int a=20;
		int b=50;
		int c=a*b;
		System.out.println(c);
	}
	
	static void div()
	{
		int a=10;
		float b=20.5f;
		float c=a/b;
		System.out.println(c);
	}
	
	static void mod()
	{
		byte a=10;
		float b=20.5f;
		float c=a%b;
		System.out.println(c);
	}
	
	public static void main(String[] args)
	{
		add();
		sub();
		mul();
		div();
		mod();
	}

}
