package assignments;

//WAP on method overloading 

public class Assignment18 
{
	static void add(int a, int b)
	{
		int sum=a+b;
		System.out.println("Sum of two integers: " +sum);
	}
	static void add(double a, double b)
	{
		double sum=a+b;
		System.out.println("Sum of two doubles: " +sum);
	}
	void add(int a, int b, int c)
	{
		int sum=a+b+c;
		System.out.println("Sum of three integers: " +sum);
	}
	public static void main(String[] args) 
	{
		add(10,20);
		add(10.25,26.31);
		Assignment18 a=new Assignment18();
		a.add(10, 20, 30);
	}

}
