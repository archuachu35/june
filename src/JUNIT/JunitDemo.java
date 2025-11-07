package JUNIT;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
ChromeDriver driver;
@Before
public void setUp()
{
	driver=new ChromeDriver();
	driver.get("http://www.facebook.com");
}
@Test
public void titleVerification()
{
	String actual=driver.getTitle();
	String exp="Google";
	if
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("fail");
		
		
	}
}
@Test
public void pagecontains
@After
public void stop()
{
driver.quit();

	}
}

