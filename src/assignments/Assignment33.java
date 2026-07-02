package assignments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

//WAP to include all possible ArrayList properties
public class Assignment33 
{

	public static void main(String[] args) 
	{
		ArrayList<Integer> li=new ArrayList<Integer>();
		li.add(10);
		li.add(70);
		li.add(1, 20);
		li.add(30);
		li.add(40);
		li.add(50);
		
		ArrayList<Integer> li1=new ArrayList<Integer>();
		li1.add(10);
		li1.add(1, 20);
		li1.add(60);
		li1.add(30);
		li1.add(40);
		li1.add(50);
		System.out.println(li);
		System.out.println(li1);
		boolean b=li.addAll(li1);
		System.out.println(b);
		System.out.println(li);
		System.out.println("Iteration using Iterator");
		Iterator<Integer> i1=li.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		System.out.println("Iteration using ListIterator next");
		ListIterator<Integer> i2=li.listIterator();
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		System.out.println("Iteration using ListIterator previous");
		while(i2.hasPrevious())
		{
			System.out.println(i2.previous());
		}
		boolean b1=li.addAll(2, li1);
		System.out.println(b1);
		System.out.println(li);
		int i=li.get(2);
		System.out.println(i);
		li.removeAll(li1);
		System.out.println(li);
		li1.clear();
		System.out.println(li1);
		
		boolean b2=li1.isEmpty();
		System.out.println(b2);
		boolean b3=li1.contains(50);
		System.out.println(b3);
		boolean b4=li.containsAll(li1);
		System.out.println(b4);
		li.remove(0);
		System.out.println(li);
	
	}

}
