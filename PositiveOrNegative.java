package Asignment_22_05_26;
import Asignment_22_05_26.PositiveOrNegative;
import java.util.Scanner;
public class PositiveOrNegative {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		int Num = sc.nextInt();
		if (Num >0){
			System.out.println("Entered Number is positive");
		}	
		else if (Num<0) {		
			System.out.println("Entered Number is Negative");
		}	
		else {	
			System.out.println("Number is Zero");
		}
		sc.close();
	}
}
