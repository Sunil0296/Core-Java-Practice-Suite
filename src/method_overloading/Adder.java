package method_overloading;

public class Adder {

	int x=10, y=20;
	
	void sum() {
		System.out.println(x+y);
	}
	
	
	void sum(int x, int y) {
		System.out.println(x+y);
	}
	
	
	void sum(double x , double y) {
		System.out.println(x+y);
	}
	
	
	void sum(int x , double y) {
		System.out.println(x+y);
	}
	
	
	void sum(double y , int x) {
		System.out.println(x+y);
	}
	
}
