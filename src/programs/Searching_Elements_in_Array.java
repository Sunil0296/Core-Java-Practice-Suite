package programs;

import java.util.Scanner;

public class Searching_Elements_in_Array {

	public static void main(String[] args) {
		
		int a[] = {10,45,89,30,28,60};
		
//		int num = 28;
		Scanner scanner = new  Scanner(System.in);
		System.out.println("Enter the array element to be searched :");
		int num = scanner.nextInt();
		
		boolean status = false;
		
		for(int i=0; i<=5; i++) {
			
			if(num==a[i]) {
				System.out.println("Element found");
				status=true;
				break;
			}
		}
		
			if(status==false) {
				System.out.println("Element not found...!!!");

			}
	}
}
