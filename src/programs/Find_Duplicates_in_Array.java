package programs;

public class Find_Duplicates_in_Array {

	
	public static void main(String[] args) {
		
		int a[] = {10,20,30,10,50,10};
		
		int num=10;
		int count = 0;

			for(int x:a) {
				
				if(x==num) {
					count++;
				}
			}
			
			System.out.println("Number of times repeated :"+count);
	}
}
