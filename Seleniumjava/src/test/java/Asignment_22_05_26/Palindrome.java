package Asignment_22_05_26;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number :");
		
		int number = sc.nextInt();
		
		int a= number;
		int b = 0;
		
		while (number !=0) {
			int digit = number % 10;
			b = b*10 + digit;
			number = number / 10;
		}
		
		if (a==b) {
			System.out.println(a + "  is a palindromeNumber" );
			

		}
		
		else {
			System.out.println(a + "  is not a palindromeNumber" );
			
		}
		
		// TODO Auto-generated method stub
sc.close();
	}

}
