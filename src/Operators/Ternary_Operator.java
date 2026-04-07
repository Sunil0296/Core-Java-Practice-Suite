package Operators;

public class Ternary_Operator {

	public static void main(String[] args) {
		
		//ex1
		int a=10 ,b=30;
		int res =(a<b)?a:b;
		System.out.println(res);
		
		//ex2
		int person_age=19;
		String res2= (person_age>=18) ? "Eligible":"Not Eligible";
		System.out.println(res2);
		
		//ex3
		int x= (1==1)? 10:20;
		System.out.println(x);
	}
}
