package Asignment_21_05_26;
import Asignment_21_05_26.Square;
public class Square {
		int a = 5;
		int b;
		public int S() {
			b=a*a;
			return b;
		}
		
		public static void main(String[] args) {
			
			Square obj =new Square();
			int ans = obj.S();
			System.out.println("answer is " +  ans);
			// TODO Auto-generated method stub
		}
	}
