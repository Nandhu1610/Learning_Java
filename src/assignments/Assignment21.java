package assignments;

import java.util.Date;

//WAP to get current, past and future time and extract current date and put in format(DD/MM/YYYY)
public class Assignment21 
{
	public static void main(String[] args) 
	{
		Date d=new Date();
		System.out.println(d.getTime());
		Date d1=new Date(d.getTime());
		System.out.println(d1);
		Date d2=new Date(d.getTime()-(1000*60*60*24*1l));
		Date d3=new Date(d.getTime()+(1000*60*60*24*1l));
		System.out.println(d2);
		System.out.println(d3);
		String format=d1.toString();
		System.out.println(format);
		String format1=d2.toString();
		System.out.println(format1);
		String format2=d3.toString();
		System.out.println(format2);
		//current date
		String date=format.substring(8, 10);
		String month=format.substring(4, 7);
		String year=format.substring(format.length()-4);
		System.out.println(date);
		System.out.println(month);
		System.out.println(year);
		//past date
		String date1=format1.substring(8, 10);
		String month1=format1.substring(4, 7);
		String year1=format1.substring(format1.length()-4);
		System.out.println(date1);
		System.out.println(month1);
		System.out.println(year1);
		//future date
		String date2=format2.substring(8, 10);
		String month2=format2.substring(4, 7);
		String year2=format2.substring(format2.length()-4);
		System.out.println(date2);
		System.out.println(month2);
		System.out.println(year2);
		//System.out.println(date.concat(month).concat(year));
		System.out.println("Current date is: "+date.concat("/").concat(month).concat("/").concat(year));
		System.out.println("Past date is: "+date1.concat("/").concat(month1).concat("/").concat(year1));
		System.out.println("Future date is: "+date2.concat("/").concat(month2).concat("/").concat(year2));
	}

}
