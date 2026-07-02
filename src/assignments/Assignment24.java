package assignments;

import java.util.Scanner;

//WAP that uses matches string function for possible scenarios
public class Assignment24 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the email address-->");
		String email=s.next();
		boolean b=email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
		System.out.println(b);
		String no=s.next();
		boolean b1=no.matches("[0-9]\\d{9}");
		System.out.println(b1);
		String a="Nandhini Ramakrishnan";
		boolean b2=a.matches("(.*)r(.*)");
		System.out.println(b2);
		s.close();
	}

}
