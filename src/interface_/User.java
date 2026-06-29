package interface_;

public class User {
public static void main(String[] args) {
	
	Lenovo lenovo = new Lenovo();
	lenovo.copy();
	lenovo.cut();
	lenovo.paste();
	lenovo.capture();
	lenovo.security();
	Laptop.audio();
	
	System.out.println("====================");
	
	HP hp = new HP();
	hp.copy();
	hp.cut();
	hp.paste();
	hp.printing();
}
}
