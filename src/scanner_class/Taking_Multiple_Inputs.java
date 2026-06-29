package scanner_class;

import java.util.Scanner;

public class Taking_Multiple_Inputs {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int num1 = scanner.nextInt();
		System.out.println("Given value of  is :"+num1);
		
		
		System.out.println("Enter a number : ");
		int num2 = scanner.nextInt();
		System.out.println("Given values of is : "+ num2);
		
		System.out.println("Sum of two numbers is :" +(num1+num2));
	}
}
