package Asignment_22_05_26;

import java.util.Scanner;

public class CountOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter Number :");
		
		int Number =sc.nextInt();
		
		int count =0;
		int temp = Number;
		
		if(temp ==0) {
			count =1;
			
		}
		else {
			
			while (temp!=0) {
				temp = temp /10;
				count++;
			}
			
		}
		
		System.out.println("Number of digits " + count);
		sc.close();

	}

}
