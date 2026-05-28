package Asignment_22_05_26;
import java.util.Scanner;
import Asignment_22_05_26.DivisibleNumber;
public class DivisibleNumber {
public static void main (String []args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a numer : ");	
		int a = sc.nextInt();
	
	if (a % 5 ==0 && a % 11==0 ) {
		System.out.println("The number is divisibe by both 5 and 11");	
	}
	else {
		System.out.println("The number is not divisibe by 5 and 11");
	}
	sc.close();
}}

