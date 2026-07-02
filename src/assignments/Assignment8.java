package assignments;

//Write a Program on nested if Else Block_Case

public class Assignment8 
{

	public static void main(String[] args) 
	{
		int a=10;
		if(a==0)
		{
			System.out.println("Zero");
		}
		else
		{
			if(a>0)
				if(a%2==0)
				{
					System.out.println("a is Positive Even");
				}
				else
				{
					System.out.println("a is Positive Odd");
				}
			else if(a%2==0)
			{
				System.out.println("a is Negative Even");
			}
			else
			{
				System.out.println("a is Negative Odd");
			}
		}
	}

}
