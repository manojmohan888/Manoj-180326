package Asignment_22_05_26;
import Asignment_22_05_26.PassOrFail;
import java.util.Scanner;
public class PassOrFail {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter mark : ");
		int mark = sc.nextInt();
		if (mark > 40 ) {
			System.out.println("Student is passed");
		}
		else {
			System.out.println("Student is not passed");
		}
		sc.close();
	}
}
