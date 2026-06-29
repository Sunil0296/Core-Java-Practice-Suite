package class_object;

public class Many_classes_one_main_method {

	
	public static void main(String[] args) {
		
//		 object should be created inside the main method!!
//    main method can be in same class or some other class
		Class class1 = new Class();
		  class1.eid=101;
		  class1.ename="sunil";
		  class1.job="sdet";
		  class1.sal=25000;
		  
		  class1.display();
		  
		  System.out.println("=====================");
		  
	Class  class2 = new Class();
		   class2.eid=102;
		   class2.ename="naveen";
		   class2.job="delevoper";
		   class2.sal=50000;
		   
		   class2.display();
		   
		  System.out.println("=====================");
		  
		  Class class3 = new Class();
		  		class3.eid=104;
		  		class3.ename="kiran";
		  		class3.job="ruby developer";
		  		class3.sal=100000;
		  		
		  		class3.display();

	}
	
}
