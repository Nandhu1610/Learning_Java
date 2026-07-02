package assignments;

//WAP on using StringBuilder methods on a given string
public class Assignment32 
{
	public static void main(String[] args) 
	{
		StringBuilder s=new StringBuilder("Nandhini");
		s.append(" Ram");
		System.out.println(s);
		s.insert(9, "Hi ");
		System.out.println(s);
		s.replace(9, s.length(), " ");
		System.out.println(s);
		s.delete(9,11);
		System.out.println(s);
		s.reverse();
		System.out.println(s);
		int cp=s.capacity();
		System.out.println(cp);
		char ch=s.charAt(5);
		System.out.println(ch);
		int l=s.length();
		System.out.println(l);
		String s1=s.substring(5);
		String s2=s.substring(5, 7);
		System.out.println(s1);
		System.out.println(s2);
	}

}
