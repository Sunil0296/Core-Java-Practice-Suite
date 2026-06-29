package overridingMethod;



class Bank{
	
	double roi() {
		return 0.0;
	}
}


class ICICI  extends Bank{
	double roi() {
		return 200.9;
	}
}


class SBI extends Bank{
	double roi() {
		return 11.5;
	}
}




public class OverridingMethod {
public static void main(String[] args) {
	Bank bnk = new Bank();
	System.out.println(bnk.roi());
	
	ICICI ic = new ICICI();
	System.out.println(ic.roi());
	
	SBI sbi = new SBI();
	System.out.println(sbi.roi());
	
	
}
}
