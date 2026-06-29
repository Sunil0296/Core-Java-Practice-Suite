package exception_Handling;

import java.util.Scanner;

public class Try_catch {
public static void main(String[] args) {
	
	
	
	System.out.println("Program Started....");
	Scanner scanner = new Scanner(System.in);
	System.out.println("Enter a number:");
	int num =	scanner.nextInt();
	try {
	
	System.out.println(100/num);
	}
	catch(ArithmeticException e){
		System.out.println("Invalid data provided....");
		System.out.println(e.getMessage());
	}
	
	
	
	
	
	
}
}
