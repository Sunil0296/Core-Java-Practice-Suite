package conditional_Statements;

public class Largest_Of_Three_Numbers {

	public static void main(String[] args) {
		
		/*
		 * a>b and a>c a is largest
		 * b>a and b>c	b is largest
		 * c>a and c>b  c is largest
		 */
		
		
		int a=26, b=12, c=22;
		
		if(a>b && a>c) {
			System.out.println("a is Largest");
		}
		else if(b>a && b>c){
			System.out.println("b is Largest");
		}
		else {
			System.out.println("c is Largest");
		}
	}
}
