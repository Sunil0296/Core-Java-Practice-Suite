package wrapper_classes;

public class Un_Boxing {
public static void main(String[] args) {
	
//	convert object type to primitive == " UN-BOXING "
	
	
	int i=10;
	Integer obj = i;
	System.out.println(obj);
	
	
	double d = 10.0;
	Double dobj = d;
	System.out.println(dobj);


	char c = 'A';
	Character cobj = c;
	System.out.println(cobj);
	
	boolean b = true;
	Boolean bobj = b;
	System.out.println(bobj);
	
//	convert object type to primitive == " UN-BOXING "
	int intvalue = obj;
	double dvalue = dobj;
	char cvalue =cobj;
	boolean bvalue =bobj; 
	
	System.out.println(intvalue);
	System.out.println(dobj);
	System.out.println(cvalue);
	System.out.println(bvalue);
	
}
	
}
