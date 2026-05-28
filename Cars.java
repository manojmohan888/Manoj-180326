package Asignment_21_05_26;
import Asignment_21_05_26.Cars;
public class Cars {
public void CarDetails() {
		
		String Brand = "Toyota";
		String Model = "Innova";
		int Price = 2500000;
		System.out.println("Car is brand is  " + Brand +" "+ Model + " and Price is " + Price );
	}
	public void StartCar(){
		
		System.out.println("Car is Started");
	}		  
public void StopCar(){
		System.out.println("Car is Stoped");
	}	

	public static void main(String[] args) {
		
		Cars C = new Cars();
		C.CarDetails();
		C.StartCar();
		C.StopCar();
		// TODO Auto-generated method stub
	}
}
