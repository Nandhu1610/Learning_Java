package assignments;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

//WAP to show upcasting to Set and perform Set properties 
public class Assignment35 
{
	public static void main(String[] args) 
	{
		Set<String> s=new HashSet<String>();
		s.add("Nandhini");
		s.add("Ram");
		s.add("Barani");
		s.add("Aadhi");
		s.add("Nandhini");
		System.out.println("Set1:-->"+s);
		boolean b=s.contains("Ram");
		System.out.println("Contains:-->"+b);
		boolean b3=s.isEmpty();
		System.out.println("Is Empty:-->"+b3);
		s.remove("Nandhini");
		System.out.println("Remove object:-->"+s);
		int size=s.size();
		System.out.println("Size:-->"+size);
		System.out.println("Itertion using Iterator:");
		Iterator<String> i1=s.iterator();
		while (i1.hasNext()) 
		{
			System.out.println(i1.next());	
		}
		
		Set<String> s1=new HashSet<String>();
		s1.addAll(s);
		s1.add("Krish");
		System.out.println("Set2:-->"+s1);
		boolean b1=s1.containsAll(s);
		System.out.println("Contains All:-->"+b1);
		boolean b2=s1.equals(s);
		System.out.println("Equals:-->"+b2);
		s1.removeAll(s);
		System.out.println("Remove all:-->"+s1);
	}

}
