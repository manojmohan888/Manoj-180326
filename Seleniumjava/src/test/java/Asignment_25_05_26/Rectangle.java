package Asignment_25_05_26;

public class Rectangle extends Shape{
	
	double length,width;
	
	
	Rectangle (double length, double width){
		
		this.length = length;
		this.width = width;
		
		
	}
	
	public void area() {
		double area = length *width;
		
		System.out.println("Area of Rectangle :" + area);
	}

}
