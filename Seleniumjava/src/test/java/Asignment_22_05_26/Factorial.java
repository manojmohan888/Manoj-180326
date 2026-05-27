package Asignment_22_05_26;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		
		int Number = sc.nextInt();
		
		int factorial = 1;
		
		for (int i=1; i<=Number; i++) {
		
		factorial = factorial * i ;
		}
		
		System.out.println("Factorial of " + Number +  factorial);
		sc.close();

	}
}




