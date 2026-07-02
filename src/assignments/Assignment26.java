package assignments;

import java.util.Arrays;
import java.util.Scanner;

//WAP by using String function(toCharArray())
//take user input String and convert to array format
public class Assignment26 
{
	public static void main(String[] args) 
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the String value-->");
		String s=input.next();
		char c[]=s.toCharArray();
		for(int i=0;i<s.length();i++)
		{
			//System.out.println(c[i]);
		}
		System.out.println(Arrays.toString(c));
		input.close();
	}

}
