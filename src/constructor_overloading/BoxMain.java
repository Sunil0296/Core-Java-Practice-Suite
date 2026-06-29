package constructor_overloading;

public class BoxMain {

	
	public static void main(String[] args) {
		
		
		Box b = new Box(); //default constructor
			System.out.println(b.volume());
			
			
		Box b1 = new Box(22.3) ; //parameterized constructor
			System.out.println(b1.volume());
		
			
		Box b2 = new Box(10.1, 22.3 , 22.9);//parameterized constructor
			System.out.println(b2.volume());
	}
}
