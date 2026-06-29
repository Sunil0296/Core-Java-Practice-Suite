package wrapper_classes;

public class Data_Conversion {
public static void main(String[] args) {
	
//	String to primitive data conversion
//	String  ---> int double , boolean , char
	
	
//	String to int conversion
	
	String s1 = "10";
	String s2 = "20";
	
	int sum =	Integer.parseInt(s1)+Integer.parseInt(s2);
	System.out.println(sum);
	
	
	
//	String to decimal conversion
	
	String s3  = "10.0";
	String s4  = "5.5";
	
	double sum1=	Double.parseDouble(s3)+Double.parseDouble(s4);
	System.out.println(sum1);


//  String to boolean conversio
	
	String s5 = "true";
	boolean boolvalue=	Boolean.parseBoolean(s5);
	System.out.println(boolvalue);

	
//	String to  char  conversion
	
//		String s = 'A';  not possible
		
System.out.println("------------------------------------------------");



// int double , boolean , char   --->  String 
	
	int x = 100;
String s=String.valueOf(x);

	double d = 22.3;
String ss = 	String.valueOf(d);

	boolean b = true;
String sss =	String.valueOf(b);

	char c ='A';
String ssss =	String.valueOf(c);


//   int to  double conversion
	int xx=100;
	double dd = xx;
	System.out.println(dd);
	
//	double to int not possible
	
}
}
