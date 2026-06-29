package programs;

import java.util.Arrays;

public class Sorting_Array_Elements {

	public static void main(String[] args) {
		
		int a[] = {100,300,500,200,400};
		
		System.out.println("Before sorting :"+Arrays.toString(a));
		
//		now sort the array
		Arrays.sort(a);
		System.out.println("After sorting :"+Arrays.toString(a));
		
		
		
//		Sorting Strings
		
		String b[] = {"A" , "c" , "D" , "B"};
		System.out.println("Before sorting:"+Arrays.toString(b));
		Arrays.sort(b);
		System.out.println("After sorting :"+Arrays.toString(b));
	}
}
