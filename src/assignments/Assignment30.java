package assignments;

import java.util.Arrays;
import java.util.Scanner;

//WAP to check given string contains how many alphabets, numbers, special characters
public class Assignment30 
{
	static int countOfAlphabet=0;
	static int countOfNumeric=0;
	static int countOfSpecialCharacters=0;
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the String-->");
		String name=s.next();
		char c[]=name.toCharArray();
		System.out.println(Arrays.toString(c));
		for(int i=0;i<name.length();i++)
		{
			boolean b=Character.isAlphabetic(c[i]);
			boolean b1=Character.isDigit(c[i]);
			if(b==true)
			{
				countOfAlphabet++;
			}
			if(b1==true)
			{
				countOfNumeric++;
			}
		}
		System.out.println("Count of Alphabet in the given string is: "+countOfAlphabet);
		System.out.println("Count of Numeric in the given string is: "+countOfNumeric);
		countOfSpecialCharacters=c.length-(countOfAlphabet+countOfNumeric);
		System.out.println("Count of Special Characters in the given string is: "+countOfSpecialCharacters);
		s.close();
	}
}
