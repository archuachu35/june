package JUNIT;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatorprgm {
ChromeDriver driver;

@Before
public void setUp()
{
	driver=new ChromeDriver();
	driver.get("http://www.facebook.com");
}
@Test
public void login()
{
	
	
	driver.findElement(By.name("email")).sendKeys("abc@123");
	driver.findElement(By.id("pass")).sendKeys("abcqs");
	driver.findElement(By.name("login")).click();
}
}

		
			
			
	



