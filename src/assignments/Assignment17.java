package assignments;

//WAP to call a constructor overloading 

public class Assignment17 
{	
	int length;
	int breadth;
	Assignment17()
	{
		length=0;
		breadth=0;
	}
	Assignment17(int l, int b)
	{	
		length=l;
		breadth=b;	
	}
	void displayArea()
	{	
		int area=length*breadth;
		System.out.println(area);
	}
	public static void main(String[] args) 
	{
		Assignment17 a1=new Assignment17();
		System.out.println("Area of Default rectangle is: ");
		a1.displayArea();
		Assignment17 a2=new Assignment17(10,20);
		System.out.println("Area of Parameterized rectangle is: ");
		a2.displayArea();
	}

}
