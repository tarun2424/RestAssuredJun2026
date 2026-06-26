package demo1;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsExample {

	@Test
	public void tc1() {
		System.out.println("TestCase1");
	}
	
	@Test
	public void tc2() {
		System.out.println("TestCase2");
	}
	
	@Test
	public void tc3() {
		System.out.println("TestCase3");
	}
	
	@BeforeTest
	public void open() {
		System.out.println("Open");
	}
	
	@AfterTest
	public void close() {
		System.out.println("Close");
	}
	
	@BeforeMethod
	public void openBrowser() {
		System.out.println("Open Browser");
	}
	
	@AfterMethod
	public void closeBrowser() {
		System.out.println("Close Browser");
	}
}
