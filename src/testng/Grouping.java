package testng;

import org.junit.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class Grouping {
	@BeforeTest
	public void setup()
	{
		System.out.println("browser open");
	}
	@BeforeMethod
	public void urlloading()
	{
		System.out.println("url loading");
	}
	@Test(groups = {"smoke"})
	public void test1()
	{
		System.out.println("test1");
	}
	@Test(groups = {"regression"})
	public void test2()
	{
		System.out.println("test2");
	}
	@Test(groups = {"smoke,regresstion"})
	public void test3()
	{
		System.out.println("test3");
	}
	@Test(groups = {"sanity"})
	public void test4()
	{
		System.out.println("test4");
	}
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("reporting");
	}
	@AfterTest
	public void aftertest()
	{
		System.out.println("close");
	}
}
