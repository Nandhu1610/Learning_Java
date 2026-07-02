package assignments;

import java.util.Scanner;

//WAP on Switch Case

public class Assignment16 
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the number from 1 to 7 to know the day of the week: ");
		int a=s.nextInt();
		switch(a)
		{
		case 1: System.out.println("Today is Monday");
				break;
		case 2: System.out.println("Today is Tuesday");
				break;
		case 3: System.out.println("Today is Wednesday");
				break;
		case 4: System.out.println("Today is Thursday");
				break;
		case 5: System.out.println("Today is Friday");
				break;
		case 6: System.out.println("Today is Saturday");
				break;
		case 7: System.out.println("Today is Sunday");
				break;
		default: System.out.println("Please enter the correct input");
		}
		s.close();
	}

}
