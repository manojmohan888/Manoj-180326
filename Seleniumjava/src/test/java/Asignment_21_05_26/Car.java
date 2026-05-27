package Asignment_21_05_26;

public class Car {
	
	public void CarDetails() {
		
		String Brand = "Toyota";
		String Model = "Innova";
		int Price = 2500000;
		
		System.out.println("Car is " + Brand + Model + "and cost is " + Price );
	}
	
	public void StartCar(){
		
		
		System.out.println("Car is Started");
	}
			  
public void StopCar(){
		
		
		System.out.println("Car is Stoped");
	}	

	
	

	public static void main(String[] args) {
		
		Car C = new Car();
		C.CarDetails();
		C.StartCar();
		C.StopCar();
			
		
		
		// TODO Auto-generated method stub

	}

}
