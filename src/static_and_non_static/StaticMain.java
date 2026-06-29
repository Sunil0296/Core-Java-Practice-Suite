package static_and_non_static;

public class StaticMain {

	
	public static void main(String[] args) {
		
		
		System.out.println(StaticDemo.a); //classname.variable
		StaticDemo.m1();    // classname.method
		
		StaticDemo staticDemo =  new StaticDemo();
				System.out.println(staticDemo.b);
				staticDemo.m2();
				staticDemo.m3();
		
	}
}
