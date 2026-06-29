package programs;

public class Find_Even_and_Odd_numbers_in_Array {

	
	public static void main(String[] args) {
		
		int a[] = {10,20,33,48,19,7,6};
		
		int even=0;
		int odd=0;
		
		for(int value :a) {
			
			if(value%2==0) {
				even++;
			}else {
				odd++;
			}
		}
		
		System.out.println("Number of Even numbers :"+even);
		System.out.println("Number of odd  numbers :"+odd);

		
	}
}
