package oops;

public class Greetings {

//	1)methods with no return type and no parameter

	
	void m1() {
		System.out.println("//	1)methods with no return type and no parameter\r\n"
				+ "");
	}
	
	
//	2)methods with return type and no parameter

	 String m2() {
		 return("//	2)methods with return type and no parameter\r\n"
		 		+ "");
	 }
	 
	 
	//  3)methods with no return type and  takes parameter
	 void m3(String name) {
		 System.out.println(name);
	 }
	 
	 
//		4)methods with return type and takes parameter
	 	String m4(String name) {
	 		return (name);
	 	}
}
