package assignments;

import java.util.Scanner;

//WAP to take array size and array elements from user during runtime  
//and printing sum of array elements
public class Assignment27 
{
	public static void main(String[] args) 
	{
		Scanner input=new Scanner(System.in);
		System.out.print("Enter the Size of Array-->");
		int sum[]=new int[input.nextInt()];
		int sum1=0;
		for(int i=0;i<sum.length;i++)
		{
			System.out.print("Enter the value for index position "+i);
			sum[i]=input.nextInt();
			sum1=sum1+sum[i];
		}
		System.out.println(sum1);
		input.close();
	}

}
