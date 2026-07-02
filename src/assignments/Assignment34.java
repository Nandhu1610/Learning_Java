package assignments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

//WAP to show upcasting to list and perform List properties 
public class Assignment34 
{
	public static void main(String[] args) 
	{
		List<Character> li=new ArrayList<Character>();
		li.add('a');
		li.add('b');
		li.add('c');
		li.add('d');
		li.add('e');
		li.add(0, 'z');
		System.out.print("Before addall method:-->");
		System.out.println(li);
		System.out.print("After addall method using indexing:-->");
		li.addAll(1, li);
		System.out.println(li);
		li.addAll(li);
		System.out.print("After addall method:-->");
		System.out.println(li);	
		boolean b=li.contains('z');
		System.out.println("Contains:-->"+b);
		
		List<Character> li1=new ArrayList<Character>();
		li1.add('f');
		li1.add('g');
		li1.add('h');
		li1.add('a');
		System.out.println("List2:-->"+li1);
		boolean b1=li.containsAll(li1);
		System.out.println("ContainsAll:-->"+b1);
		boolean b2=li.equals(li1);
		System.out.println("Equals:-->"+b2);
		char c=li1.get(li1.size()-1);
		System.out.println("Get the value at the given index:-->" +c);
		int i=li.indexOf('c');
		System.out.println("Finding the index of object:-->"+i);
		boolean b3=li.isEmpty();
		System.out.println("Checking the list is empty or not:-->"+b3);
		li1.remove(2);
		System.out.println("Removing element at the given index position:-->"+li1);
		int i1=li.size();
		System.out.println("Size of the list1:-->"+i1);
		System.out.println("Iteration using Iterator");
		Iterator<Character> i2=li1.iterator();
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		System.out.println("Iteration using ListIterator using Next");
		ListIterator<Character> i3=li1.listIterator();
		while(i3.hasNext())
		{
			System.out.println(i3.next());
		}
		System.out.println("Iteration using ListIterator using Previous");
		while (i3.hasPrevious()) 
		{
			System.out.println(i3.previous());	
		}
	}

}
