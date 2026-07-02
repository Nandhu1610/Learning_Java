package assignments;

//WAP for using  string functions(include all possible string functions)
public class Assignment22 
{
	public static void main(String[] args) 
	{
		String s="Nandhini Ramakrishnan";
		int size=s.length();
		System.out.println(size);
		int index=s.indexOf('n');
		System.out.println(index);
		int index1=s.indexOf("Nandhini");
		System.out.println(index1);
		int index2=s.indexOf('n', 5);
		System.out.println(index2);
		String uc=s.toUpperCase();
		System.out.println(uc);
		String lc=s.toLowerCase();
		System.out.println(lc);
		String s1=s.concat(" Family");
		System.out.println(s1);
		boolean b=s.contains("Nandhini");
		System.out.println(b);
		String s2="nandhini ramakrishnan";
		boolean b1=s.equals(s2);
		System.out.println(b1);
		boolean b2=s.equalsIgnoreCase(s2);
		System.out.println(b2);
		char c=s.charAt(7);
		System.out.println(c);
		String s3=s.substring(9);
		System.out.println(s3);
		String s4=s.substring(13, s.length());
		System.out.println(s4);
		String s5=s1.replace('F', 'f');
		System.out.println(s5);
		String s6=s1.replace("Family", "Home");
		System.out.println(s6);
		String s7=s1.replaceAll("[A-Z]", " ");
		System.out.println(s7);
		String s8=s7.trim();
		System.out.println(s8);
		boolean b3=s7.isEmpty();
		System.out.println(b3);
		System.out.println(s.matches("(.*)nan(.*)"));
		char c1[]=s.toCharArray();
		System.out.println(c1);
	}

}
