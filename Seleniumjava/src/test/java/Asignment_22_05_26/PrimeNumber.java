package Asignment_22_05_26;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.println("Enter a Number :");
		
		int num =sc.nextInt();
		
		boolean isPrime = true ;
		
		if (num<=1) {
			
			isPrime = false;
		}
		else {
			
			for (int i=2; i<=Math.sqrt(num); i++) {
				
				if (num % i ==0) {
					
					isPrime = false;
					break;
					

				}
			}
		}
		
		if(isPrime ) {
			
			System.out.println(num + " Number is a PrimeNumber ");
			
		}
		else {
			System.out.println(num + " Number is not a PrimeNumber ");
		}
		
		sc.close();


	}

}

