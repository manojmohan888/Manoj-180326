package Asignment_21_05_26;

public class Book {
String Tittle;
String Author;
int price;


public  void DisplayBook1 () {
	 String Tittle = "Sample";
	 String Author = "Someone";
	 int price = 1020;
	 
	 System.out.println(Tittle  + Author  + price);
}
	 
	 
	 

	public static void main(String[] args) {
		
		Book B = new Book();
		B.DisplayBook1();
		
		// TODO Auto-generated method stub

	}
}


