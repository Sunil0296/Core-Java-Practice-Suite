package inheritance;



class P {
	int a;
	void submit() {
		System.out.println(a);
	}
}


class Q extends P {
	int b;
	void display() {
		System.out.println(b);
	}
}


class C extends Q {
	int c;
	void print() {
		System.out.println(c);
	}
}


public class MultiInheriance {
public static void main(String[] args) {
	
	C c = new C();
	  c.a=1;
	  c.submit();
	  c.b=2;
	  c.display();
	  c.c=3;
	  c.print();
	  
	  
}
}
