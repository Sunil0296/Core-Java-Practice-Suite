package collections;

import java.util.HashMap;

public class HashMapDemo {
public static void main(String[] args) {
	
//	Declaration
	HashMap<Integer,String> hm = new HashMap<Integer,String>();
	
//	Adding pairs
	hm.put(101, "SUNIL");
	hm.put(102, "Naveen");
	hm.put(103, "SUNIL");
	hm.put(104, "Kiran");
	System.out.println(hm);
	
//	size
	System.out.println(hm.size());
	
//	remove pair
	hm.remove(103);
	System.out.println(hm);
	
//	access value
	hm.get(104);
	System.out.println(hm.get(104));
	
//	get all keys
	System.out.println(hm.keySet());
	
//	get all values
	System.out.println(hm.values());
	
//  get both key and values
	System.out.println(hm.entrySet());
	
	
	for(int h:hm.keySet()) {
		System.out.println(h +" "+hm.get(h));
	}
}
}
