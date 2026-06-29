package interface_;

public interface Laptop {

	
	public void copy();
	
	public void paste();
	
	public void cut();
	
	public void keyboard();
	
//	default()  and static()        // java  8 feature
	default void security() {
		System.out.println("please implement");
	}
	
	
//	static()
	static void audio() {
		System.out.println("Please implement");
	}
	
}
