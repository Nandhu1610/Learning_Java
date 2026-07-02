package assignments.selenium;

public class ArrayProgram 
{
	public static void main(String[] args) 
	{
		int arr[]=new int[4];
		arr[0]=10;
		arr[1]=15;
		arr[2]=13;
		arr[3]=12;
		int noToCheck=15;
		for(int i=0;i<4;i++)
		{
			if(noToCheck==arr[i])
			{
				System.out.println("Number is present in the array");
			}
		}
	}
	
}
