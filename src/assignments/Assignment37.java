package assignments;

import java.util.Enumeration;
import java.util.Vector;

//WAP to show all possible properties for Vector
public class Assignment37 
{
	public static void main(String[] args) 
	{
		Vector<String> v1=new Vector<String>();
		v1.addElement("Nandhini");
		v1.addElement("Ram");
		v1.addElement("Sow");
		v1.addElement("Aadhi");
		System.out.println(v1);
		int capacity=v1.capacity();
		System.out.println("Capacity:-->"+capacity);
		boolean b1=v1.contains("Ram");
		System.out.println("Contains:-->"+b1);
		String s1=v1.elementAt(1);
		System.out.println("Element at given position:-->"+s1);
		v1.remove("Nandhini");
		System.err.println("Remove:-->"+v1);
		Enumeration<String> e1=v1.elements();
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
	}

}
