package this_keyword;

public class This_Keyword {

	int x,y ; // class variables
	
	
	void setData(int x, int y) {  // local variables
		this.x=x;
		this.y=y;
		
	}
	
	
	void display() {
		System.out.println(x+" "+y);
	}
	
	public static void main(String[] args) {
		This_Keyword tk = new This_Keyword();
					 tk.setData(10, 22);
					 tk.display();
	}
}
