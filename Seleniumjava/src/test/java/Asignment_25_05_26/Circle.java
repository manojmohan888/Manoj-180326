package Asignment_25_05_26;

public class Circle extends Shape {
	
	double radius ;
	
	Circle(double radius){
		this.radius = radius;
			
		
	}
	
	public void area () {
		double area = Math.PI * radius *radius;
		System.out.println("Area of circle is " + area);
	}


	

}
