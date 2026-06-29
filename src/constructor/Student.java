package constructor;

public class Student {

	
	int sid;
	String sname;
	char grade;
	
	
//	default constructor
	Student(){
		sid=101;
		sname="sunil";
		grade='A';
	}
	
	
	
	void printStudentData() {
		System.out.println(sid+" "+sname+" "+grade);
	}
	
//	constructor name should be same as class name
//	parameterized constructor
	Student(int id, String name , char g){
		sid=id;
		sname=name;
		grade=g;
	}
	
}

