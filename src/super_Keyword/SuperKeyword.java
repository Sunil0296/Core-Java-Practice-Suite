package super_Keyword;



class Animal{
	String color = "white";
	void display() {
		
		
		System.out.println(color);
	}
	
	
	void eat() {
		System.out.println("Before eating....");
	}
	
	
	Animal(){
		System.out.println("this is animal");
	}
	
	Animal(String name){
		System.out.println(name);
	}
}


class Dog extends Animal{
	String color = "Black";
	void display() {
		System.out.println(super.color);
	}
	
	void eat() {
		//System.out.println("After eating....");
		super.eat();
	}
	
	
	
	//constructor
	Dog(){
		super();
		//System.out.println("This is constructor....");
	}
	
	
	Dog(String name){
		super(name);
	}
	
}





public class SuperKeyword {
public static void main(String[] args) {
	Dog dg =  new Dog("sunil");
	dg.display();
	dg.eat();
}
}
