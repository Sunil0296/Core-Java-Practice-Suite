package getters_and_setters;

public class AccountMain {

	
	public static void main(String[] args) {
		
		Account ac = new Account();
				ac.setAccno(64145);
				ac.setName("Sunil kumar R");
				ac.setAmount(5000);
				
				
				System.out.println(ac.getAccno());
				System.out.println(ac.getName());
				System.out.println(ac.getAmount());
	}
	
	
}
