package assignments;

//WAP that uses replaceAll string function for possible scenarios
public class Assignment25 
{
	public static void main(String[] args) 
	{
		String s="Nandhini Ramakrishnan 1/111 @2026";
		String s1=s.replaceAll("[a-z]", "");
		System.out.println(s1);
		String s2=s.replaceAll("[A-Z]", "h");
		System.out.println(s2);
		String s3=s.replaceAll("[0-9]", "Family");
		System.out.println(s3);
		String s4=s.replaceAll("[@#$^&]", "");
		System.out.println(s4);
	}

}
