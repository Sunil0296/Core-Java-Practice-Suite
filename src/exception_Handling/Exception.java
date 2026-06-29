package exception_Handling;

import java.util.Scanner;

public class Exception {
public static void main(String[] args) {
	
	System.out.println("Prgram started .....");

	Scanner scanner = new Scanner(System.in);
//	example 1
	/*
	System.out.println("Enter a number");
	int num=	scanner.nextInt();
	System.out.println(100/num);
	*/
	
	
//	expamle 2
	/*
	int a[] = new int[5];
	System.out.println("Enter positions from [0-4]");
	int position =	scanner.nextInt();
	System.out.println("Enter thr value :");
	int value =	scanner.nextInt();
	a[position]=value;
	System.out.println(a[position]);
	*/
	
	
//	example 3
	/*
	String s ="123433";
int num =	Integer.parseInt(s);
System.out.println(num);
*/
	
	
	
	String s ="sunil kumar r";   
	int num =	Integer.parseInt(s);
	System.out.println(num);
	  							//NumberFormatException
	
	
	
	
	
	
}
}
