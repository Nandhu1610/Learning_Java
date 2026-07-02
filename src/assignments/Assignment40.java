package assignments;

import java.util.InputMismatchException;
import java.util.Scanner;

//Creare an array of a specific size , pass values more than the size and handle the exception
public class Assignment40 
{
	public static void main(String[] args)
	{
		try
		{
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int arr[]=new int[s1.nextInt()];
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("Enter the value at index position: "+i);
			arr[i]=s1.nextInt();
		}
		s1.close();
		}
		catch(ArrayIndexOutOfBoundsException a)
		{
			System.out.println("Please enter the value within the array length ");
		}
		catch(NegativeArraySizeException c)
		{
			System.out.println("Size of an array cannot be negative");
			try
			{
				Scanner s1=new Scanner(System.in);
				System.out.println("Enter the size of an array");
				int arr[]=new int[s1.nextInt()];
				for(int i=0;i<arr.length;i++)
				{
					System.out.println("Enter the value at index position: "+i);
					arr[i]=s1.nextInt();
				}
				s1.close();
			}
			catch(NegativeArraySizeException d)
			{
				System.out.println("Size of an array must be integer value only");
		    }
			catch(InputMismatchException b)
			{
				System.out.println("Please enter only Integer value");
			}
		}
		catch(InputMismatchException b)
		{
			System.out.println("Please enter only Integer value");
		}
	}
}
