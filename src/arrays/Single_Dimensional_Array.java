package arrays;

import java.util.Arrays;

public class Single_Dimensional_Array {

	public static void main(String[] args) {
		
//		Declare ana array
//		add values into array
//		find size of an array
//		read single value from array
//		read multiple values from array
		
		
//		1. Declare an array
		//int a[] = new int[5];   // or 
		int a[] = {100,250,20,330,440};
		
//		2. Add values into array
		/* a[0]=100;
		 a[1]=250;
		 a[2]=20;
		 a[3]=330;
		 */
		 
//		3. Read multiple values from array
		 Arrays.toString(a);
		 System.out.println(Arrays.toString(a));
		 
//		4. Find size of an array
		 System.out.println(a.length);
		 
//		5. Read single value from array
		 System.out.println(a[0]);
		 System.out.println(a[1]);
		 System.out.println(a[2]);
		 System.out.println(a[3]);
		 System.out.println(a[4]);
		 
//		6. for loop
		 for(int i=0; i<=a.length-1; i++) {
			 System.out.print(a[i]+" ");
		 }
		 
//		7, for each loop
		 for(int x:a) {
			 System.out.println(x);
		 }
		 
		 
	}
}
