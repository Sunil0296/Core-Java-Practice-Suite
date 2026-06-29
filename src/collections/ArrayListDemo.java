package collections;

import java.util.ArrayList;

public class ArrayListDemo {
public static void main(String[] args) {
	
//	Declaration
	ArrayList list = new ArrayList();
	
//	Adding data into Array
	list.add(100);
	list.add("SUNIL KUMAR R");
	list.add('S');
	list.add(true);
	list.add(22.2);
	list.add(100);
	list.add(null);
	list.add(null);
	
//	Size of array
	System.out.println("Size of arraylist :"+list.size());
	
//	printing arraylist
	System.out.println("printing arralist :"+list);
	
//	remove from arraylist  based on index
	list.remove(2);
	System.out.println("After removing : arralist :"+list);
	
//	insert in middle of arraylist
	list.add(6, "kiran");
	System.out.println("After Adding arralist :"+list);
	
//	replacement in arraylist
	list.set(0, "selenium");
	System.out.println("After replacing  arralist :"+list);
	
//	specific element
	System.out.println(list.get(1));
	
//	reading all the elements from arraylist
	for(int i=0; i<=list.size()-1; i++) {
		System.out.println(list.get(i));
	}
	
//	for each loop
	for(Object x:list) {
		System.out.println(x);
	}

	
//  check arrayList is empty or not
	System.out.println(list.isEmpty());
	
//	remove all elements from arraylist
//	list.clear();
	
	ArrayList list2 = new ArrayList();
	list2.add(22.2);
	list2.add(null);
	list.removeAll(list2);
System.out.println(list);
	

	
	
	
	
}
}
