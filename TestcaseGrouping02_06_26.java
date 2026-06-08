package SeleniumWebDriver;

import org.testng.annotations.Test;

public class TestcaseGrouping02_06_26 {
	
	@Test(groups= {"smoke"})
	public void test1() {
		System.out.println("This is test1");
	}
	@Test(groups= {"smoke"})
	public void test2() {
		System.out.println("This is test2");
	}
	@Test(groups= {"smoke" ,"Regression"})
	public void test3() {
		System.out.println("This is test3");
	}
	@Test(groups= {"smoke"})
	public void test4() {
		System.out.println("This is test4");
	}
}
