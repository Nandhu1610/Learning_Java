package assignments;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

//WAP to show upcasting to Collection and perform Collection properties 
public class Assignment36 
{
	public static void main(String[] args) 
	{
		Collection<String> c1=new ArrayList<String>();
		c1.add("Nandhini");
		c1.add("Nandhini");
		c1.add("Ram");
		c1.add("Sow");
		c1.add("Aadhi");
		System.out.println("Collection1:-->"+c1);
		boolean b1=c1.contains("Ram");
		System.out.println("Contains:-->"+b1);
		boolean b3=c1.isEmpty();
		System.out.println("Empty:-->"+b3);
		c1.remove("Nandhini");
		System.out.println("Remove:-->"+c1);
		System.out.println("Iteration using Iterator");
		Iterator<String> i1=c1.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
		Collection<String> c2=new ArrayList<String>();
		c2.addAll(c1);
		c2.add("Ashok");
		System.out.println("Collection2:-->"+c2);
		boolean b2=c2.containsAll(c1);
		System.out.println("Contains All>-->"+b2);
		c2.removeAll(c1);
		System.out.println("Remove All:-->"+c2);
	}

}
