package constructor;

public class StudentMain {

	public static void main(String[] args) {
		
		
		// Student student = new Student(); // default constructor
		
		Student student = new Student(101, "sunil", 'A') ;
				student.printStudentData();
		
	}
}
