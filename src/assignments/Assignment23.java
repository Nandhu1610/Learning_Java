package assignments;

import java.util.Scanner;

//WAP to take user input string, reverse that string and check  string is Palindrame or not
public class Assignment23 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the String Value-->");
		String input=s.next();
		String output="";
		for(int i=input.length()-1;i>=0;i--)
		{
			char c=input.charAt(i);
			output=output+c;
		}
		System.out.println("Input String is-->"+input);
		System.out.println("Output String is-->"+output);
		if(input.equals(output))
		{
			System.out.println("String is Palindrome");
		}
		else
		{
			System.out.println("String is not Palindrome");
		}
		s.close();
	}

}
