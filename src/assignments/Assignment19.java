package assignments;

//WAP on super calling statement 
class Student
{
	Student(String name)
	{
		System.out.println("Parent Constructor called. Name: "  +name);
	}
}
public class Assignment19 extends Student
{
	Assignment19(String name, int rollNumber)
	{
		super(name);
		System.out.println("Child Constructor called. rollNumber: "+rollNumber);
	}
	public static void main(String[] args) 
	{
		new Assignment19("Nandhini", 10);
	}

}
