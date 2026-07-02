package assignments;

//WAP on this calling statement 
public class Assignment20 
{
	Assignment20()
	{
		System.out.println("Default Constructor Called");
	}
	Assignment20(String title)
	{
		this();
		System.out.println("Book title: "+title);
	}
	Assignment20(String title, double price)
	{
		this(title);
		System.out.println("Book Price: "+price);
	}
	public static void main(String[] args) 
	{
		new Assignment20("Core Java", 1000);
	}

}
