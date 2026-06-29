package collections;

import java.util.ArrayList;
import java.util.HashSet;

public class HashSetDemo {
public static void main(String[] args) {
	
	
//	declaration
//	HashSet<String> set = new HashSet<String>();
	HashSet set = new HashSet();
	set.add(100);
	set.add(100);
	set.add(10.5);
	set.add('S');
	set.add(null);
	set.add(null);
	set.add("sunilkuamr r");
	System.out.println(set);
	
	//size
	System.err.println(set.size());
	
//	remove element
	set.remove(100);
	System.out.println("After removing :"+set);
	
//	insert element in middle is not possible in set collection
//	access specific element is not possible
	
	
//	convert hashset to arraylist
	ArrayList al = new ArrayList(set);
	System.out.println(al.get(1));
	
	for(Object s:set) {
		System.out.println(s);
	}
	
	
	
	
	
}
}
