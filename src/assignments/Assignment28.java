package assignments;

import java.util.Arrays;
import java.util.Scanner;

//WAP to copy one array to another array in reverse order
public class Assignment28 
{
	public static void main(String[] args) 
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		String name[]=new String[input.nextInt()];
		String name1[]=new String[name.length];
		for(int i=0;i<name.length;i++)
		{
			System.out.println("Enter the value at index position "+i);
			name[i]=input.next();
			name1[i]=name[i];
		}
		System.out.println("Input Array is-->" +Arrays.toString(name));
		System.out.println("Input Array is-->" +Arrays.toString(name1));
		input.close();
	}

}
