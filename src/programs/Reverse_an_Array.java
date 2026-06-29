package programs;

public class Reverse_an_Array {

	
	public static void main(String[] args) {
		
		int a[] = {10,20,30,40,50,60};
		
		for(int i=5; i>=0; i--) {
			System.out.println(a[i]);
		}
		
		
		int i=4;
		while(i>=0) {
			System.out.println(a[i]);
			i--;
		}
	}
}
