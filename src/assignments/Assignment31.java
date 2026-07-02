package assignments;

//WAP on using StringBuffer methods on a given string
public class Assignment31 
{
	public static void main(String[] args) 
	{
		StringBuffer s=new StringBuffer("Nandhini");
		int cp=s.capacity();
		char ch=s.charAt(3);
		String s1=s.substring(5);
		String s2=s.substring(3, 8);
		System.out.println(cp);
		System.out.println(ch);
		System.out.println(s1);
		System.out.println(s2);
		s.append(" Ramakrishnan");
		System.out.println(s);
		s.insert(0, "1");
		System.out.println(s);
		s.replace(9, 10, "0123");
		System.out.println(s);
		s.delete(9, s.length());
		System.out.println(s);
		s.reverse();
		System.out.println(s);
	}

}
