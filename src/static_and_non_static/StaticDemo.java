package static_and_non_static;

public class StaticDemo {

	
	
	static int a=10;  // static variable
	int b=20;		 // non static variable


	static void m1() {	// static method
		System.out.println(a);
	}
	
	
	void m2() {			// non static method
		System.out.println(b);
	}

	
	
	
	void m3() {
		// non static methods can call both static and non static variables and methods
		m1();
		m2();
	}
	

		public static void main(String[] args) {
			
			System.out.println(a);
			m1(); // both static variable and method so can be called without object
			
			
			//non static
			StaticDemo sd = new StaticDemo();
					   System.out.println(sd.b);
					   sd.m2();
		}


}

