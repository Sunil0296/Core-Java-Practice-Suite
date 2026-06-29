package constructor_overloading;

public class Box {

	double height=0;
	double width=0;
	double depth=0;
	
	Box(){
		width=height=depth=0;
	}
	
	
	Box(double x){
		height=x;
		width=x;
		depth=x;
	}
	
	
	Box(double x, double y , double z){
		height=x;
		width=y;
		depth=z;
	}
	
	double volume() {
		return(width*height*depth);
	}
	
}
