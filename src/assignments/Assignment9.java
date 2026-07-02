package assignments;

//WAP on logical operators with AND, OR, NAND and NOR

public class Assignment9 
{

	public static void main(String[] args) 
	{
		boolean hasID=false;
		boolean hasTicket=true;
		boolean isStaff=false;
		if(hasID && hasTicket)
		{
			System.out.println("Access Granted");
		}
		if(hasTicket || isStaff)
		{
			System.out.println("Staff or Ticket based Entry Allowed");
			
     	}
		else
		{
			System.out.println("Access Denied. Needs ID or TICKET");
		}

	}

}
