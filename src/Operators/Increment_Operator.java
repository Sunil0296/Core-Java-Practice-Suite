package Operators;

public class Increment_Operator {

	public static void main(String[] args) {
		
		/*int a=100;
		//a=a+1;
		--a;
		System.out.println(a);
		*/
		
		//POST INCREMENT
		int a=150;
		int res = a++;
		System.out.println(res);
		
		//POST DECREMENT
		int b=250;
		int res1 = b--;
		System.out.println(res1);
		
		//PRE- INCREMENT
		int c=350;
		int res2 = ++c;
		System.out.println(res2);
		
		//PRE- DECREMENT
		int d=450;
		int res3= --d;
		System.out.println(res3);
		
	}
}
