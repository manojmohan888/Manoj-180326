package USTGlobal.selenium.java;

public class Methods {
	
	public void add() {
		int a = 10;
		int b = 20;
		int c = a+b;
		System.out.println("Addition is" + c);

		
	}

	public int Multpl() {
		int a= 10;
		int b= 20;
		int c= a*b;
		return c;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		Methods obj = new Methods()
;
		obj.add();
		int result = obj.Multpl();
		
		System.out.println("Answer is " + result);


	}

}
