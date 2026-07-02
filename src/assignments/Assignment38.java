package assignments;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

//WAP to show the different methods of Collections class
public class Assignment38 
{
	public static void main(String[] args) 
	{
		Collection<Integer> a1=new ArrayList<Integer>();
		a1.add(10);
		a1.add(20);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		a1.add(50);
		System.out.println(a1);
		System.out.println("Maximum:-->"+Collections.max(a1));
		System.out.println("Minimum:-->"+Collections.min(a1));
		System.out.println("Frequency:-->"+Collections.frequency(a1, 20));
		
		List<Integer> li=new ArrayList<Integer>();
		li.add(10);
		li.add(60);
		li.add(80);
		li.add(70);
		li.add(20);
		li.add(30);
		Collections.sort(li);
		System.out.println("Sorted List:-->"+li);
		int index=Collections.binarySearch(li, 20);
		System.out.println("Binary Search:-->"+index);
		Collections.reverse(li);
		System.out.println("Reversed List:-->"+li);
		Collections.shuffle(li);
		System.out.println("Shuffled List:-->"+li);
		Collections.rotate(li, 2);
		System.out.println("Rotated List:-->"+li);
		List<Integer> li1=Collections.unmodifiableList(li);
		System.out.println("Unmodifiable List:-->"+li1);
		List<Integer> li2=Collections.synchronizedList(li);
		li2.add(50);
		li2.add(100);
		System.out.println("Synchronized List:-->"+li2);
		boolean b1=Collections.disjoint(li1, li2);
		System.out.println(b1);
		Collections.fill(li, 200);
		System.out.println("List after fill:-->"+li);
		Collections.copy(li, li1);
		System.out.println("After copying:-->"+li1);
		Collections.replaceAll(li, 200, 50);
		System.out.println("After replaceall:-->"+li);
		List<Integer> li3=Collections.singletonList(10);
		System.out.println("SingletonList:-->"+li3);
	
        Set<String> s1=Collections.singleton("Nandhini");
        System.out.println("SingletonSet:-->"+s1);
        Set<String> s2=new HashSet<String>();
        s2.add("Sow");
        Set<String> s3=Collections.synchronizedSet(s2);
        s3.add("Ram");
        System.out.println("Synchronized Set:-->"+s3);
        
        Map<Integer,String> m1=Collections.singletonMap(5654645, "Nandhini");
        System.out.println("SingletonMap:-->"+m1);
        Map<Integer,String> m2=new HashMap<Integer, String>();
        m2.put(5656, "Ram");
        m2.put(5665, "Sow");
        Map<Integer, String> m3=Collections.unmodifiableMap(m2);
        System.out.println("Unmodifiable Map:-->"+m3);
        Map<Integer, String> m4=Collections.synchronizedMap(m2);
        System.out.println("Synchronized Map:-->"+m4);
		}

}
