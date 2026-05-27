package Labsection;

public class MethodsWithParm {
	
	static String EName = "BBBD";
	
	public void EmployDetails () {
		
		String Name = "Jose";
		int Id = 183764;
		System.out.println(Name);
		System.out.println(Id);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodsWithParm M = new MethodsWithParm ();
		M.EmployDetails();
		System.out.println(EName);

	}

}
