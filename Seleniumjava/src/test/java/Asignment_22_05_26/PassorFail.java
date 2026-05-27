package Asignment_22_05_26;

import java.util.Scanner;

public class PassorFail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter mark : ");
		
		int mark = sc.nextInt();
		
		if (mark > 40 ) {
			System.out.println("Student passed");
		}
		else {
			System.out.println("Student not passed");
		}
		sc.close();

	}

}
