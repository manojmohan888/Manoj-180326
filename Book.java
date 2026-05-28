package Asignment_21_05_26;
import Asignment_21_05_26.Book;
public class Book {
	String Tittle;
	String Author;
	int price;

	public  void DisplayBook1 () {
		 String Book_Title = "Vivarthanam";
		 String Book_Author = "ONV";
		 int Book_price = 1020;
		  
		 System.out.println("Book Tittle is " + Book_Title );
		 System.out.println( "Book Author is " + Book_Author );
		 System.out.println("Book  price is " +Book_price);
	}

		public static void main(String[] args) {
			
			Book B = new Book();
			B.DisplayBook1();
		// TODO Auto-generated method stub
		}
	}

