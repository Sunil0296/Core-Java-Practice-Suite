package arrays;

import java.util.Arrays;

public class Two_Dimensional_Array {

	public static void main(String[] args) {
		
//		Declare ana array
//		add values into array
//		find size of an array
//		read single value from array
//		read multiple values from array
		
//		1. Declare an array
		
		int a[][]= new int[4][2];
//		or
		/*
		int a[][] = {
				{120,20},
				{220,330},
				{49,33},
				{45,90}
		}
		*/
		
//		2. Add values into array
		a[0][0]=120;
		a[0][1]=20;
		
		a[1][0]=220;
		a[1][1]=330;
		
		a[2][0]=49;
		a[2][1]=33;
		
		a[3][0]=45;
		a[3][1]=90;
		
//		3. Find size of an array
		System.out.println(a.length);
		System.out.println(a[0].length);
		System.out.println(a[1].length);
		
//		4. Read single value from array
		System.out.println(a[0][0]);
		System.out.println(a[0][1]);
		System.out.println(a[1][0]);
		System.out.println(a[1][1]);
		System.out.println(a[2][0]);
		System.out.println(a[2][1]);
		System.out.println(a[3][0]);
		System.out.println(a[3][1]);
		

		
		System.out.println("----------------------");
		
		
		
//		5. for loop
		
		for(int i=0; i<=a.length-1;i++) {
			
			for(int j=0; j<=a[i].length-1;j++) {
				System.out.print(a[i][j]+" ");
			}System.out.println();
		}
		
		System.out.println("----------------------");
		
		
//		6. for each loop
		
		for(int arr[]:a) {
			
			for(int x:arr) {
				System.out.print(x+" ");
			}System.out.println();
		}
		
	}
}
