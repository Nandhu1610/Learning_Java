package assignments;

//WAP: a) byte into int b) int into byte c) float into double
public class Assignment46 
{
	public static void main(String[] args) 
	{
		byte a=10;
		int b=a; //Implicit widening
		int b1=(int) a; //Explicit Widening
		System.out.println(b);
		System.out.println(b1);
		
		int c=20;
		byte d=(byte) c; //Explicit Narrowing
		System.out.println(d);
		
		float f=2.65f;
		double h=f; //Implicit widening
		double h1=(double) f; //Explicit Widening
		System.out.println(h);
		System.out.println(h1);
	}
}
