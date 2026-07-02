package assignments;

import java.util.Scanner;

//WAP using scanner class to calculate area and circumference of square 
//triangle rectangle and circle 

public class Assignment15 
{

	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the value of area:->");
		int area=s.nextInt();
		int squarecircumference=4*area;
		System.out.println("Circumference of Square is: " +squarecircumference);
		
		System.out.print("Enter the value of breath:->");
		int breath=s.nextInt();
		System.out.print("Enter the value of height:->");
		int height=s.nextInt();
		double trianglearea=0.5*breath*height;
		System.out.println("Area of Triangle is: " +trianglearea);
		
		System.out.print("Enter the value of c:->");
		int c=s.nextInt();
		int trianglecircumference = area+breath+c;
		System.out.println("Circumference of Triangle is: " +trianglecircumference);
		
		System.out.print("Enter the value of length:->");
		int length=s.nextInt();
		int rectanglearea=length*breath;
		System.out.println("Area of Rectangle is: "+rectanglearea);
		int rectanglecircumference=2*(length+breath);
		System.out.println("Circumference of Rectangle is: "+rectanglecircumference);
		
		System.out.print("Enter the value of radius:-> ");
		int radius=s.nextInt();
		double circlearea=Math.PI*radius*radius;
		System.out.println("Area of Circle is: "+circlearea);
		double circlecircumference=2*Math.PI*radius;
		System.out.println("Circumference of Circle is: "+circlecircumference);
		
		s.close();
	}

}
