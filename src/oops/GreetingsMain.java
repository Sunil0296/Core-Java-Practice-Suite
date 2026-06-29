package oops;

public class GreetingsMain {

	
	public static void main(String[] args) {
		
		Greetings greetings = new Greetings();
					//m1
				  greetings.m1();
				  
				  //m2
				 String s= greetings.m2();
				 System.out.println(s);
//				 or
				 System.out.println(greetings.m2());
				 
				 
				 //m3
				 greetings.m3("//  3)methods with no return type and  takes parameter\r\n"
				 		+ "");
				 
				 
				 //m4
				String s1 =  greetings.m4("//	4)methods with return type and takes parameter\r\n"
				 		+ "");
				System.out.println(s1);
//				or
				System.out.println(greetings.m4("//	4)methods with return type and takes parameter\r\n"
						+ ""));
				 
	}
}
